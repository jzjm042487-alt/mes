<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <van-form @failed="onFailed" @submit="submitForm" style="padding-bottom: 0.65rem;">
            <van-cell-group inset>
              <van-field v-model="headData.momnumber" label="单据编号" name="pattern" placeholder="单据编号" readonly />
              <van-field v-model="headData.momdocumenttime" is-link readonly name="momdocumenttime" label="单据时间"
                placeholder="点击选择时间" @click="showPicker = true; pickerType = 1"
                :formatter="(val: any) => val.substring(0, 10)" />
              <van-field v-model="headData.momhandledby" label="申请人" name="pattern" placeholder="申请人" readonly />
              <van-field v-model="headData.momwarehousename" label="仓库" is-link readonly name="momwarehouse" required
                placeholder="点击选择仓库" @click="showPicker = true; pickerType = 2"
                :rules="[{ required: true, message: '仓库不能为空' }]" />
              <van-field v-model="headData.momreportlossestypename" label="报损类型" is-link readonly v-show="false"
                name="momreportlossestypename" placeholder="点击选择类型" @click="showPicker = true; pickerType = 3" />
              <van-field v-model="headData.MomScrapNo" label="单号"  name="MomScrapNo" required
                placeholder="点击输入单号"  :rules="[{ required: true, message: '单号不能为空' }]" />
              <van-field v-model="headData.momnotes" rows="2" autosize label="备注" type="textarea" maxlength="100"
                placeholder="请输入备注" show-word-limit />
            </van-cell-group>
            <!-- 分割线 -->
            <van-sticky :offset-top="0">
              <van-row align="center" style="background-color: #eff2f5ef;">
                <van-col span="18"><van-divider content-position="left"
                    :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">物料信息</van-divider></van-col>
                <van-col span="6"><van-button @click="showAdd" icon="plus" type="primary"
                    size="small">选择物料</van-button></van-col>
              </van-row>
            </van-sticky>
            <!-- 主列表 -->
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :show-close="true"
              :card-class-name="showCard">
              <template #status_slot="{ row }">
                <el-tag v-if="row.momisspecialuse === '1'" type="success" effect="dark">是</el-tag>
                <el-tag v-else type="info" effect="dark">否</el-tag>
              </template>
              <template #default="{ row }">
                <el-row class="el-descriptions">
                  <el-col :span="10" class="card-col">
                    <div v-if="row.momisspecialuse === '1'" style="padding: 0 0.04rem 0.09rem 0.1rem;text-align: left;">
                      <span class="van-field__label">工号:</span>
                      <span style="word-break: break-all;">{{ row.momjobnumber }}</span>
                    </div>
                  </el-col>
                  <el-col :span="14" class="card-col">
                    <div v-if="row.momisspecialuse === '1'" style="padding: 0 0.04rem 0.09rem 0.1rem;text-align: left;">
                      <span class="van-field__label">部件号:</span>
                      <span style="word-break: break-all;">{{ row.momcomponentdrawing }}</span>
                    </div>
                  </el-col>
                </el-row>
              </template>
            </FormCard>

            <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;">
              <van-button round block type="primary" native-type="submit">
                提交
              </van-button>
            </div>
          </van-form>
        </div>
      </div>
      <!-- 抽屉选项 -->
      <van-popup v-model:show="showPicker" position="bottom">
        <van-date-picker @confirm="onConfirm" @cancel="showPicker = false" :min-date="minDate"
          v-if="pickerType === 1" />
        <!-- 仓库 -->
        <van-picker :columns="cangkuOpt" @confirm="onConfirm" @cancel="showPicker = false"
          :columns-field-names="{ text: 'momwarehousename', value: 'id' }" v-if="pickerType === 2" />
        <!-- 类型 -->
        <van-picker :columns="typeOpt" @confirm="onConfirm" @cancel="showPicker = false" 
          :columns-field-names="{ text: 'label', value: 'value' }" v-if="pickerType === 3" />
      </van-popup>
      <van-back-top bottom="0.5rem" />
    </main>
    <AddMaterial ref="ADD" @submit="Add"></AddMaterial>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { parseTime } from "@/utils/tool";
import { ElLoadingService, ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted } from "vue";
import FormCard from "@/components/FormCard.vue";
import AddMaterial from "./component/AddMaterial.vue";
import router from "@/router";

interface Picker {
  selectedIndexes: number[],
  selectedOptions: any[],
  selectedValues: string[],
}
const ADD = ref();
/* ✨ 变量 */

// 基础信息
const headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "1", //0草稿  1保存
  id: "", //id
  momnumber: "", //单据编号
  momwarehousingunit: "", //出库单位
  momwarehouse: "", //出库仓库
  mombranch: "",
  momassignmentgroup: "",
  momhandledby: "", //申请人
  momreviewer: "", //审核人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //单据时间
  momdocumenttype: "5", //单据类型
  momreportlossestype: 6,//报损类型
  momreportlossestypename: "复检不合格",//报损类型
  momnotes: "", //工单备注
  MomScrapNo: "",//单号
})
let listData = ref<any[]>([
])
// 卡片字段
let fieldConf = [{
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
  prop: "momphysicallnventory",
}, {
  prop: "momisspecialuse",
  label: "是否专用:",
  slot: "status_slot"
}, {
  prop: "momquantity",
  label: "数量:",
  type: "number",
},]


/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
const pickerType = ref(1);
const minDate = new Date();

let cangkuOpt = ref<any[]>([]);//仓库

const typeOpt = [
  {
    value: 5,
    label: "烘干超次"
  },{
    value: 6,
    label: "复检不合格"
  },{
    value: 7,
    label: "其他原因"
  },
]
// 下拉选择事件
const onConfirm = (e: Picker) => {
  switch (pickerType.value) {
    case 1:
      headData.momdocumenttime = e.selectedValues.join('/');
      break;
    case 2:
      headData.momwarehouse = e.selectedOptions[0]["id"];
      headData.momwarehousename = e.selectedOptions[0]["momwarehousename"];
      listData.value = [];
      break;
    case 3:
      headData.momreportlossestype = e.selectedOptions[0]["value"];
      headData.momreportlossestypename = e.selectedOptions[0]["label"];
      break;
    default:
      break;
  }
  showPicker.value = false;
};
const showCard = function (row: any) {
  if (Object.prototype.hasOwnProperty.call(row, 'check') && row.check === false) {
    return 'close-anima';
  }
  return ''
}


/* ✨ 函数 */

// 新增
function showAdd() {
  if (!headData.momwarehouse) {
    ElMessage.warning('请先选择仓库！');
    return;
  }
  ADD.value.initData(headData.momwarehouse, listData.value);
}
// 确认新增
function Add(arr: any[]) {
  listData.value = arr;
  listData.value.forEach(v => {
    v.momreservoirarea = v.momreservoirareaid;
    v.momavailablestock = v.momphysicallnventory;
    v.mommaterialid = v.id;
    v.momisspecialuse = v.momisspecialuse * 1;
    v.momquantity = v.momquantity;
    v.momgoodsallocationname = v.momgoodsallocation;
    v.momgoodsallocation = v.momgoodsallocationid;
  });
}
// 提交
function submitForm() {
  const arr = listData.value.filter(item => item.check);//过滤被叉掉的数据
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  let msg = '';
  let flag = arr.some((item, index) => {
    if (isNaN(item.momquantity) || item.momquantity <= 0) {
      msg = `第${index + 1}行数量填写错误！`
    }
    if (item.momquantity > item.momphysicallnventory) {
      msg = `第${index + 1}行数量超出！`
    }
    if (item.momisspecialuse && !item.momjobnumber ) {
      msg = `第${index + 1}行专用工号部件号未填；`
    }
    return msg;
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = '3';
    body.details = listData.value;
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/saveBFData", body).then((res) => {
      if (res.status == 200) {
        ElNotification.success({
          title: "提示",
          message: res.info,
          duration: 4000
        });
        router.go(-1);
        $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertMenuQty/baosunMenu/1`, {},false)
      }
    })
  }
}
// 初始化
function initData() {
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getMaxCode', {
      nowDate: parseTime(new Date(), '{y}{m}{d}'),
      status: headData.momdocumenttype,
    }, false).then((res) => { Object.assign(headData, res.data); headData.momreviewer = headData.momhandledby;
      headData.momreportlossestype = 4;
     }),
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => {
      cangkuOpt.value = res.data;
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
  initData();
})
</script>

<style scoped>
.el-tab-pane {
  padding-top: 10px;
}

.picker-bar {
  display: flex;
  align-items: center;
  padding: 10px 20px 8px 20px;
  justify-content: space-between;
  border-bottom: 1px solid rgba(57, 66, 100, .08);
}

.picker-body {
  display: flex;
  height: 100%;
  overflow: auto;
}
</style>