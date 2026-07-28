<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <van-form @failed="onFailed" @submit="submitForm">
            <van-cell-group inset>

              <van-field v-model="headData.momnumber" label="单据编号" name="momnumber" placeholder="单据编号" readonly />
              <van-field v-model="headData.momdocumenttime" label="单据时间" name="momdocumenttime" placeholder="单据时间"
                readonly />
              <van-field v-model="headData.momassignmentgroup" label="所属作业组" name="momassignmentgroup" placeholder="作业组"
                readonly />
              <van-field v-model="headData.momapplicant" label="申请人" name="pattern" placeholder="申请人" readonly />
              <van-field v-model="headData.momwarehousename" label="仓库" name="momwarehousename" placeholder="仓库"
                readonly />

              <van-field v-model="headData.momjobnumber" label="工号" name="momjobnumber" placeholder="工号" readonly />
              <van-field v-model="headData.momcomponentdrawing" label="部件图号" name="momcomponentdrawing" placeholder="部件图号"
                readonly />
              <van-field v-model="headData.momnotes" label="退库原因" name="momnotes" placeholder="退库原因"  rows="2" autosize type="textarea" maxlength="100"/>
            </van-cell-group>
            <!-- 分割线 -->
            <van-sticky :offset-top="0">
              <van-row align="center" style="background-color: #eff2f5ef;">
                <van-col span="24"><van-divider
                    :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">物料信息</van-divider></van-col>
              </van-row>
            </van-sticky>
            <!-- 主列表 -->
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2">
            </FormCard>

            <div style="margin: 16px;">
              <van-button round block type="primary" native-type="submit">
                提交
              </van-button>
            </div>
          </van-form>
        </div>
      </div>
      <van-back-top bottom="0.5rem" />
    </main>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { ElLoadingService, ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted } from "vue";
import FormCard from "@/components/FormCard.vue";
import router from "@/router";
import { parseTime } from "@/utils/tool";

/* ✨ 变量 */

// 基础信息
const headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "1", //0草稿  1保存
  id: "", //id
  momnumber: "", //单据编号
  momwarehouse: "", //出库仓库
  momwarehousename: "",//仓库名称
  mombranch: "",
  momassignmentgroup: "",//作业组
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //单据时间
  momdocumenttype: "2", //单据类型
  momnotes: "", //工单备注
})
let routeQuery = ref<any>({ id: '', }) //上一个页面的传参
let listData = ref<any[]>([
])
// 卡片字段
let fieldConf = [{
  label: "物料名称:",
  prop: "mommaterialname",
  span: 12,
}, {
  label: "牌号:",
  prop: "momweldingmaterialgrade",
  span: 12,
}, {
  label: "规格:",
  prop: "momspecifications",
  span: 12,
}, {
  label: "单位:",
  prop: "momunit",
  span: 12,
}, {
  label: "数量:",
  prop: "momquantity",
  span: 12,
}, {
  label: "检验编码:",
  prop: "mominspectioncode",
  span: 12,
}, {
  label: "可退库数:",
  prop: "canreturnstock",
  span: 12,
}, {
  label: "退库数量:",
  prop: "qty",
  type: 'number',
  span: 12,
},]

/* ✨ 弹窗选择器 */


/* ✨ 函数 */
// 提交
function submitForm() {
  const arr = listData.value.filter((v) => !isNaN(v.qty) && v.qty > 0);
  if (arr.length === 0) {
    ElMessage.warning('请至少填写一个退库数量！');
    return;
  }
  let msg = '';
  let flag = arr.some((item, index) => {
    if (item.qty > item.canreturnstock) {
      msg = `第${index + 1}行数量超出！`
      return true;
    }
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = '3';
    body.details = arr;
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/returnStockApp", body).then((res) => {
      if (res.status == 200) {
        ElNotification.success({
          title: "提示",
          message: "提交成功",
        });
        router.go(-1);
      }
    })
  }
}
// 初始化
function initData() {
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: routeQuery.value.id }, false)
      .then((res) => {
        Object.assign(headData,res.data);
        headData.momdocumenttime = parseTime(new Date());
        listData.value = res.data.details;
        headData.momreviewer = headData.momapplicant;
      }),
  ]).then((res) => {
    Serve.close();
  })
}

/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};

onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params);
  }
  initData();
})
</script>

<style scoped>
.el-tab-pane {
  padding-top: 10px;
}
</style>