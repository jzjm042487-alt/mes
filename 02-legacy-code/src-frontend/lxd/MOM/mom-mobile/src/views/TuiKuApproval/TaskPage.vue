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
              <van-field v-model="headData.statusTxt" label="单据状态" name="statusTxt" placeholder="单据状态" readonly />
              <van-field v-model="headData.momwarehousename" label="仓库" name="momwarehousename" placeholder="仓库"
                readonly />
              <van-field v-model="headData.momjobnumber" label="工号" readonly name="momjobnumber" />
              <van-field v-model="headData.momcomponentdrawing" label="部件图号" readonly name="momcomponentdrawing" />
              <van-field v-model="headData.momapplicant" label="申请人" name="pattern" placeholder="申请人" readonly />
              <van-field v-model="headData.momassignmentgroup" label="所属班组" name="momassignmentgroup" placeholder="班组"
                readonly />
              <van-field v-model="headData.momnotes" label="退库原因" name="momnotes" placeholder="退库原因"  rows="2" autosize type="textarea" maxlength="100" readonly/>
            </van-cell-group>
            <!-- 分割线 -->
            <van-sticky :offset-top="0">
              <van-row align="center" style="background-color: #eff2f5ef;">
                <van-col span="24"><van-divider content-position="center"
                    :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">物料信息</van-divider></van-col>
              </van-row>
            </van-sticky>
            <!-- 主列表 -->
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="ClickCard">
              <template #status_slot="{row}">
                <el-tag v-if="row.momisspecialuse==='1'" type="success" effect="dark">是</el-tag>
                <el-tag v-else type="info" effect="dark">否</el-tag>
              </template>
            </FormCard>

            <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;">
              <van-button round block type="primary" native-type="submit">
                确 认
              </van-button>
            </div>
          </van-form>
        </div>
      </div>
      <van-popup v-model:show="showPicker" position="bottom" style=" height:55%;overflow: hidden;">
        <van-picker :columns="FilterHuoWei" @confirm="onConfirm" @cancel="onCancel"
          :columns-field-names="{ text: 'name', value: 'index' }">
          <template #title>
            <el-input v-model="search" placeholder="货位筛选" style="width: 50%;">
              <template #append><el-icon @click="openCamera" style="color:#409eff ;">
                    <FullScreen />
                  </el-icon></template>
            </el-input>
          </template>
        </van-picker>
      </van-popup>
      <van-back-top bottom="0.5rem" />
    </main>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted, computed } from "vue";
import FormCard from "@/components/FormCard.vue";
import router from "@/router";
import { scanQRCode } from "@/utils/tool";

interface Picker {
  selectedIndexes: number[],
  selectedOptions: any[],
  selectedValues: string[],
}
/* ✨ 变量 */

const routeQuery = reactive({ id: '' });
// 基础信息
const headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "1",
  statusTxt: "待退库",
  id: "", //id
  momnumber: "", //单据编号
  momwarehousingunit: "", //出库单位
  momwarehouse: "", //出库仓库
  momwarehousename: "",
  mombranch: "",
  momassignmentgroup: "",
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //单据时间
  momdocumenttype: "2", //单据类型
  momnotes: "", //工单备注
})
let listData = ref<any[]>([]);
let Row = ref<any>({ mominspectioncode: '' });//点击的物料行
// 卡片字段
const fieldConf = [{
  label: "物料名称:",
  prop: "mommaterialname",
}, {
  label: "牌号:",
  prop: "momweldingmaterialgrade",
}, {
  label: "规格:",
  prop: "momspecifications",
}, {
  label: "是否专用:",
  prop: "momisspecialuse",
  slot: "status_slot"
},  {
  label: "工号:",
  prop: "momjobnumber",
}, {
  label: "部件号:",
  prop: "momcomponentdrawing",
},  {
  label: "烘焙次数:",
  prop: "mombakingcount",
}, {
  label: "有效期:",
  prop: "momperiodvalidity",
  format: (val: string) => val.substring(0, 10)
}, {
  label: "数量:",
  prop: "momquantity",
  type: "number",
}, {
  label: "单位:",
  prop: "momunit",
}, {
  label: "检验编码:",
  prop: "mominspectioncode",
}, {
  label: "货位:",
  prop: "momgoodsallocationname",
  type: "text",
  read: true,
}, {
  label: "库区:",
  prop: "momreservoirareaname",
},]

// 打开扫码
function openCamera() {
  scanQRCode().subscribe((val:string)=>{search.value = val});

}

/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
let search = ref("");
const huoweiOpt = ref<any[]>([]);
let FilterHuoWei = computed(() => {
  if (search.value === '') {
    return huoweiOpt.value
  }
  return huoweiOpt.value.filter((item: any) => {
    return item.name.indexOf(search.value) !== -1
  })
})
// 工号

// 点击弹出货位
async function ClickCard(row: any, i: number | undefined, prop: string | undefined) {
  if (prop === 'momgoodsallocationname') {
    Row.value = row;
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData`, {
      houseid: headData.momwarehouse,
      type: headData.momdocumenttype,
    })
    showPicker.value = true;
    if (res.data) {
      huoweiOpt.value = res.data;
      huoweiOpt.value.forEach((item, index: number) => { item.index = index; })
    }
  }
}
// 下拉选择事件
const onConfirm = (e: { selectedValues: number[] }) => {
  const val = huoweiOpt.value[e.selectedValues[0]];
  Row.value.momreservoirarea = val.reservoirAreaData[0]["id"];
  Row.value.momreservoirareaname = val.reservoirAreaData[0]["name"];
  Row.value.momgoodsallocation = val["id"];
  Row.value.momgoodsallocationname = val["name"];
  showPicker.value = false;
};
const onCancel = (e: Picker) => {
  search.value = "";
  showPicker.value = false;
};

/* ✨ 函数 */
// 提交
function submitForm() {
  let msg = '';
  let flag = listData.value.some((item, index) => {
    item.momredrush = 0;
    if (item.momgoodsallocation == "") {
      msg = `第${index + 1}行未填写货位！`
    }
    if (item.momquantity > item.canreturnqty) {
      msg = `第${index + 1}行数量超出！`
    }
    return msg;
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = 1;
    body.details = listData.value;
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updateInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        ElNotification.success({
          title: "提示",
          message: "退库成功",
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
    listData.value = res.data.details;
    listData.value.forEach((item: any) => {
      item.momgoodsallocation = "";
      item.momgoodsallocationname = "";
      item.momreservoirarea = "";
      item.momreservoirareaname = "";
    });
    headData.momreviewer = headData.momapplicant;
  })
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
    router.push({ name: 'TuiKuAppHome' });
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
  display: flex;
}
</style>