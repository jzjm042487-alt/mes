<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <van-form @failed="onFailed" @submit="submitForm">
            <van-cell-group inset>
              <van-field v-model="headData.momnumber" label="单据编号" name="pattern" placeholder="单据编号" readonly />
              <van-field v-model="headData.momdocumenttime" readonly name="momdocumenttime" label="单据时间"
                :formatter="(val: any) => val.substring(0, 10)" />
              <van-field v-model="headData.momwarehousename" label="仓库" name="momwarehousename" placeholder="仓库" readonly />
              <van-field v-model="headData.momreportlossestypename" label="报损类型" name="momreportlossestypename" placeholder="报损类型" readonly />
              <van-field v-model="headData.momhandledby" label="申请人" name="momhandledby" placeholder="申请人" readonly />
              <van-field v-model="headData.momapplicant" label="审核人" name="momapplicant" placeholder="审核人" readonly />
              <van-field v-model="headData.momnotes" rows="2" autosize label="备注" type="textarea" maxlength="100"
              placeholder="请输入备注" show-word-limit />
            </van-cell-group>
            <!-- 分割线 -->
            <van-sticky :offset-top="0">
              <van-row align="center" style="background-color: #eff2f5ef;">
                <van-col span="24"><van-divider content-position="center"
                    :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">物料信息</van-divider></van-col>
              </van-row>
            </van-sticky>
            <!-- 主列表 -->
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2" >
            </FormCard>

            <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;z-index: 3;">
              <van-button round block type="primary" native-type="submit">
                确 认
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
import { ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted } from "vue";
import FormCard from "@/components/FormCard.vue";
import router from "@/router";
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();

/* ✨ 变量 */
const typeOpt = ["盘点报废","", "超期报废","",  "正常报废",  "烘干超次",  "复检不合格",  "其他原因"]
const routeQuery = reactive({ id: '' });
// 基础信息
const headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "3", // 3 待出库
  statusTxt: "待出库",
  id: "", //id
  momnumber: "", //单据编号
  momwarehousingunit: "", //出库单位
  momwarehouse: "", //出库仓库
  mombranch: "",
  momassignmentgroup: "",
  momreportlossestypename: "", //报损类型
  momhandledby: "", //经手人
  momapplicant: "", //审核人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //单据时间
  momdocumenttype: "1", //单据类型
  momnotes: "", //工单备注
})
let listData = ref<any[]>([]);
// 卡片字段
const fieldConf = [{
  label: "名称:",
  prop: "mommaterialname",
}, {
  label: "牌号:",
  prop: "momweldingmaterialgrade",
}, {
  label: "规格:",
  prop: "momspecifications",
}, {
  label: "单位:",
  prop: "momunit",
}, {
  prop: "momreservoirareaname",
  label: "库区:",
}, {
  prop: "momgoodsallocationname",
  label: "货位:",
}, {
  label: "检验编码:",
  prop: "mominspectioncode",
}, {
  prop: "mombakingcount",
  label: "烘焙次数:",
}, {
  label: "有效期:",
  prop: "momperiodvalidity",
  format: (val: string) => val.substring(0, 10)
}, {
  label: "实物库存:",
  prop: "momavailablestock",
}, {
  prop: "requirenumber",
  label: "申请数量:",
}, {
  prop: "momquantity",
  label: "报废数量:",
  type: "number",
},]

/* ✨ 弹窗选择器 */

/* ✨ 函数 */
// 提交
function submitForm() {
  const arr = listData.value;
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  let msg = '';
  let flag = arr.some((item, index) => {
    if (isNaN(item.momquantity) || item.momquantity <= 0) {
      msg = `第${index + 1}行数量填写错误！`
    }
    if (item.momquantity > item.momphysicallnventory||item.momquantity > item.requirenumber) {
      msg = `第${index + 1}行数量超出！`
    }
    return msg;
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = '1';
    body.details = listData.value;
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updateInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        let msg = "保存成功";
        ElNotification.success({
          title: "提示",
          message: msg,
          duration: 4000
        });
        router.go(-1);
      }
    })
  }
}
// 初始化
function initData() {
  const { id } = routeQuery;
  $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id }).then((res) => {
    Object.assign(headData, res.data);
    headData.momreportlossestypename = typeOpt[headData.momreportlossestype*1];
    res.data.details.forEach((item: any) => {
      item.requirenumber = item.momquantity;
    });
    listData.value = res.data.details;
  }).then(() => {
    headData.momapplicant = userStore.userInfo.name;
  });

}


/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params);
  } else {
    router.push({ name: 'ChuKuHome' });
  }
  initData();
})
</script>

<style scoped>
.el-tab-pane {
  padding-top: 10px;
}

.picker-bar {
  display: flex;
  padding: 15px 30px 10px 30px;
  justify-content: space-between;
  border-bottom: 1px solid rgba(57, 66, 100, .08);
}

.picker-body {
  height: 100%;
  overflow: auto;
}
</style>