<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <div size="large" style="padding: 0 ;overflow: auto;" class="fx-fill">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :small="true" :border="true"
          :card-class-name="()=>'nowrap'">

            <template #default="{ row, index }">
              <div style="padding: 0 14px 10px;" v-if="row.diagram">
                <div class="img">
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
                      {{ row.diagram.mompipelength - ((row.diagram.momflatsteelpost1) + row.diagram.momflatsteelpost2) }}
                    </div>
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
  
              </div>
              <div class="fx-b-c btm">
                <b class="num">{{ row.momrootnumber }}</b>
                <el-button type="primary" @click="drawerChange(index)" size="default" 
                  :disabled="(routeQuery.numberofpipes < row.number)" :loading="btnLoading">报工</el-button>
              </div>
            </template>

          </ListCard>
        </div>
      </div>
    </div>
    <!-- 弹窗 -->
    <UserSelect :show="drawer" @close="()=>{drawer = false;reportNum=0}" @refresh="loadData" @submit="onConfirm">
      <template #default>
        <el-row justify="end" style="padding:10px 20px 10px 20px;" :gutter="10">
          <el-col :span="24">
            <el-form-item label="报工数量">
              <el-input v-model="reportNum" placeholder="报工数量" type="number"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </template>
    </UserSelect>

  </div>
</template>

<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import UserSelect from "@/components/addUser.vue";
import { onMounted, ref } from "vue";
import { ElMessage } from "element-plus";
import { $post } from "@/utils/request";
import { isEmpty } from "@/utils/tool";

// 表单
let routeQuery:any = ref({ length: '', numberofpipes: '', extensionnumber: 0, loadednumber: 0, extensionids: '' }) //上一个页面的传参

// 字段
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
    label: '管屏图号',
    prop: 'componentdrawingnumber',
    span: 2,
  }, {
    label: '长度',
    prop: 'momlength',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '斜率',
    prop: 'momslope',
  }, {
    label: '左节距',
    prop: 'momleftsectiondistance',
  }, {
    label: '右节距',
    prop: 'momrightsectiondistance',
  }, {
    label: '接长形式',
    prop: 'extensiontype',
    span: 2,
  }, {
    label: '数量',
    prop: 'screensnumber',
    format: (val: string) => val === null ? '暂无' : val + ' 屏'
  }, {
    label: '已完成数',
    prop: 'finishqty',
    format: (val: string) => val === null ? '暂无' : val + ' 屏'
  },]
let listData = ref<any[]>([]);
let btnLoading = ref(false);
// 加载
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getAutomaticWeldingFeedingList', routeQuery.value)
  if (res.status == 200) {
    listData.value = res.data;
    listData.value.forEach((item:any) => {
      item.extensiontype = routeQuery.value.extensiontype;
    });
    RowRule();
  }
}
// 弹窗
let drawer = ref(false);
let clickIndex = ref(0);//点击报工的卡片序号
let reportNum: any = ref('');//报工数量
//点击报工按钮
function drawerChange(index: number) {
  drawer.value = true;
  clickIndex.value = index;
}
function RowRule() {
  let str = "";
  listData.value.map((row, index, arr) => {
    // 新增或编辑
    switch (true) {
      case isEmpty(row.diagram):
        str += `第${index + 1},`
        break;
      default:
        break;
    }
  });
  if (str) {
    ElMessage.warning({
      message: str+'条数据没有简图参数；',
    });
  }
  return !str;
}
// 确认报工
async function onConfirm(val: any/*选择的人员*/, cb: Function) {
  if (reportNum.value === '' || reportNum.value < 1) {
    ElMessage.warning("未填写报工数量！");
    cb(false);
    return;
  }
  btnLoading.value = true;
  let query:any = { collaborator: '', id: '', momnumber: '' };
  Object.assign(query, listData.value[clickIndex.value]);
  query.collaborator = val.map((v: any) => v.id);
  query.momnumber = reportNum.value;
  query.extensionids = routeQuery.value.extensionids;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/reportingAutomaticWeldingForWork', query)
  btnLoading.value = false;
  reportNum.value = '';
  if (res.status == 200) {
    ElMessage({
      type: "success",
      message: '报工成功！'
    })
    cb();
  } else {
    ElMessage({
      type: "error",
      message: res.info,
    })
  }
};


// 周期
onMounted(() => {
  if (history.state.params) {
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
  margin-bottom: 20px;
}

.num {
  color: red;
  font-size: 18px;
  margin-left: 10px;
  border: 1px solid;
  border-radius: 50%;
  padding: 0 7px;
}
.btm{
  padding:0 20px 14px 10px;
}
div,
span {
  font-size: 14px;
}
</style>
