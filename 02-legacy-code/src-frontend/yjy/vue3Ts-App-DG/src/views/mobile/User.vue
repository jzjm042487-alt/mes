<template>
  <div class="mobileForm fx-col">
    <!-- 头部 -->
    <nav class="header-search">
      <div class="head-box">
        <el-icon size="20px" @click="goBack">
          <ArrowLeft />
        </el-icon>
        <span>焊接任务</span>
      </div>
    </nav>
    <!-- 表单 -->
    <div size="large" style="padding: 0 ;overflow: auto;" class="fx-fill">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col no-search">
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">

            <template #default="{ row, index }">
              <div style="padding: 0 14px 10px;">
                <div class="img" v-if="row.diagram">
                  <span style="position: absolute; top: 45%; left: 1%;"
                    v-show="row.diagram.momflatsteelorientation === '1'">左</span>
                  <span style="position: absolute; top: 42%; right: 10%;"
                    v-show="row.diagram.momflatsteelorientation === '1'">右</span>
                  <span style="position: absolute; top: 45%; left: 1%;"
                    v-show="row.diagram.momflatsteelorientation === '0'">上</span>
                  <span style="position: absolute; top: 42%; right: 10%;"
                    v-show="row.diagram.momflatsteelorientation === '0'">下</span>

                  <span style="position: absolute; top: 45%; left: 1%;"
                    v-show="row.diagram.momflatsteelorientation === '3'">下</span>
                  <span style="position: absolute; top: 42%; right: 10%;"
                    v-show="row.diagram.momflatsteelorientation === '3'">上</span>
                  <span style="position: absolute; top: 45%; left: 1%;"
                    v-show="row.diagram.momflatsteelorientation === '4'">右</span>
                  <span style="position: absolute; top: 42%; right: 10%;"
                    v-show="row.diagram.momflatsteelorientation === '4'">左</span>

                  <div style="position: absolute; top: 12%; left: 33%;">
                    <span style="display:none">中上</span>
                    <div class="nullvalue flatsteel">
                      {{ row.diagram.mompipelength - ((row.diagram.momflatsteelpost1) + row.diagram.momflatsteelpost2) }}</div>
                  </div>
                  <div style="position: absolute; top: 66%; left:33%;"><span style="display:none">中下</span>
                    <div class="nullvalue weld">
                      {{ row.diagram.mompipelength - ((row.diagram.momweldpos) + row.diagram.momweldpos2) }}</div>
                  </div>
                  <div style="position: absolute; top: 12%; left: 17%;"><span style="display:none">左上</span>
                    <div class="nullvalue momFlatSteelPost1">{{ row.diagram.momflatsteelpost1 }}</div>
                  </div>
                  <div style="position: absolute; top: 12%; right: 13%;"><span style="display:none">右上</span>
                    <div class="nullvalue momFlatSteelPost2">{{ row.diagram.momflatsteelpost2 }}</div>
                  </div>
                  <div style="position: absolute; top: 66%; left: 13%;"><span style="display:none">左下</span>
                    <div class="nullvalue momWeldPos1">{{ row.diagram.momweldpos }}</div>
                  </div>
                  <div style="position: absolute; top: 66%; right: 25%;"><span style="display:none">右下</span>
                    <div class="nullvalue momWeldPos2">{{ row.diagram.momweldpos2 }}</div>
                  </div>
                  <div style="position: absolute; top: 12%; left: 45%;"><span style="display:none">注释文字</span><span
                      class="nullvalue" style="z-index:66">(扁钢位置)</span></div>
                  <div style="position: absolute; top: 66%; left:45%;"><span style="display:none">注释文字</span><span
                      class="nullvalue" style="z-index:66">(焊接)</span></div>

                </div>
                <div class="fx-b-c btm">
                  <b class="num">{{ row.momnumber }}</b>
                  <el-button type="primary" @click="drawerChange(index)" size="default" plain
                    :disabled="(routeQuery.numberofpipes < row.number)">报工</el-button>
                </div>
              </div>
            </template>

          </ListCard>
        </div>
      </div>
    </div>
    <!-- 弹窗 -->
    <UserSelect :show="drawer" @close="drawer = false" @refresh="loadData" @submit="onConfirm"></UserSelect>

  </div>
</template>

<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import UserSelect from "@/components/UserSelect.vue";
import { onMounted, ref } from "vue";
import { useRouter } from 'vue-router'
import { ElMessage } from "element-plus";
import { $post } from "@/utils/request";
const router = useRouter()

//上一个页面的传参
let routeQuery = ref({ length: '', numberofpipes: '', extensionnumber: 0, loadednumber: 0, id: '' }) 
// 卡片字段
let fieldConf = [
  {
    label: '工作号',
    prop: 'momjobnumber',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '部件图号',
    prop: 'partsdrawingnumber',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '长度',
    prop: 'length',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '数量',
    prop: 'screensnumber',
    format: (val: string) => val === null ? '暂无' : val + ' 屏'
  },]
let listData = ref([]);//卡片列表
let drawer = ref(false);// 弹窗
let clickIndex = ref(0);//点击报工的卡片序号
// 加载
async function loadData() {
  let res = await $post('/mock/dgmompt/dgmomgl/v1.0/AutomaticWelding/getAutomaticWeldingFeedingList', routeQuery.value)
  console.log('res=>', res);
  if (res.status == 200) {
    listData.value = res.data;
  }
}

//点击报工按钮
function drawerChange(index: number) {
  drawer.value = true;
  clickIndex.value = index;
}

// 确认报工
const onConfirm = async (val: any/*选择的人员*/) => {
  console.log('选择了=>', val);
  ElMessage({
    type: "success",
    message: '报工成功！'
  })
  router.push({ path: '/' });
};

// 返回
function goBack() {
  router.back();
}

// 周期
onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  loadData();
})
</script>

<style scoped>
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

.img {
  background-image: url(@/assets/imgs/filecontent.png);
  background-repeat: no-repeat;
  background-size: 100% 100%;
  width: 100%;
  height: 100px;
  position: relative;
  border: 1px solid #dedede;
  margin-top: 0;
  margin-bottom: 1rem;
}

.num {
  color: red;
  font-size: 18px;
  margin-left: 10px;
  border: 1px solid;
  border-radius: 50%;
  padding: 0 7px;
}</style>
