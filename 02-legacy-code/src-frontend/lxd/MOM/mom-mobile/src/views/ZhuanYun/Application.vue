<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <van-form @failed="onFailed" @submit="submitForm" style="padding-bottom: 0.65rem;">
            <van-cell-group inset>
              <van-field v-model="headData.momnumber" label="单据编号" name="momnumber" placeholder="单据编号" readonly />
              <van-field v-model="headData.momdocumenttime" is-link readonly name="momdocumenttime" label="单据时间"
                placeholder="点击选择时间" :formatter="(val: any) => val.substring(0, 10)"/>
              <van-field v-model="headData.momhandledby" label="申请人" name="momhandledby" placeholder="申请人" readonly />
              <van-field v-model="headData.momborrowandlendunitsname" label="转出仓库" is-link readonly
                name="momborrowandlendunitsname" required placeholder="点击选择仓库" @click="showHouse(2)"
                :rules="[{ required: true, message: '仓库不能为空' }]" />
              <van-field v-model="headData.momwarehousename" label="转入仓库" is-link readonly name="momwarehouse" required
                placeholder="点击选择仓库" @click="showHouse(3)" :rules="[{ required: true, message: '仓库不能为空' }]" />
              <van-field v-model="headData.momapplicant" label="收货人" name="momapplicant"
                placeholder="收货人" />
              <van-field v-model="headData.MomScrapNo" label="单号"  name="MomScrapNo" required
                placeholder="点击输入单号"  :rules="[{ required: true, message: '单号不能为空' }]" />
              <van-field v-model="headData.momnotes" rows="2" autosize label="备注" type="textarea" maxlength="100"
                placeholder="请输入备注" show-word-limit />
            </van-cell-group>
            <!-- 分割线 -->
            <van-sticky :offset-top="0">
              <van-row align="center" style="background-color: #eff2f5ef;">
                <van-col :span="modalType ? 24 : 18"><van-divider content-position="left"
                    :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">物料信息</van-divider></van-col>
                <van-col span="6" v-if="!modalType"><van-button @click="showAdd" icon="plus" type="primary"
                    size="small">选择物料</van-button></van-col>
              </van-row>
            </van-sticky>
            <!-- 主列表 -->
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :show-close="!modalType"
              :card-class-name="showCard" @click-card="ClickCard">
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
        <!-- 货位 -->
        <van-picker :columns="FilterHuoWei" @confirm="onConfirm" v-if="pickerType === 4 || pickerType === 5"
          :columns-field-names="{ text: 'name', value: 'index' }">
          <template #title>
            <el-input v-model="search" placeholder="货位筛选" style="width: 50%;">
            </el-input>
          </template>
        </van-picker>
        <!-- 仓库 -->
        <van-picker :columns="cangkuOpt" @confirm="onConfirm" @cancel="showPicker = false"
          :columns-field-names="{ text: 'momwarehousename', value: 'id' }" v-else />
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
import { ref, reactive, onMounted, computed } from "vue";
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
const enum modalTypeEnum {
  add = 0,
  edit = 1
}
const modalType = ref<modalTypeEnum>(0); // 页面展示类型
// 基础信息
const headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "", //0草稿  1保存
  id: "", //id
  momnumber: "", //单据编号
  momoutwarehouse: "",// 转出选项
  momborrowandlendunits: "", //转出id
  momborrowandlendunitsname: "", // 转出仓库
  momwarehouse: "", //转入仓库id
  momwarehousename: "", //转入仓库
  mombranch: "",
  momassignmentgroup: "",
  momhandledby: "", //经手人
  momapplicant: "",//收货人姓名
  applicantion: "",
  momdocumenttime: "", //转入时间
  momdocumenttype: "9", //单据类型
  momnotes: "", //工单备注
  MomScrapNo:"", //单号

})
let listData = ref<any[]>([
])
// 卡片字段
let fieldConf = ref<any[]>([]);
const fieldConf0 = [{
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
  label: "实物库存:",
  prop: "momphysicallnventory",
}, {
  prop: "momquantity",
  label: "数量:",
  type: "number",
},]

const fieldConf1 = [{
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
}, { /* 顺序勿动，mounted中会影响 */
  prop: "momtranshipmentkqname",
  label: "转出库区:",
}, {
  prop: "momtranshipmenthwname",
  label: "转出货位:",
  type: "text",
  read: true,
}, {
  prop: "momreservoirareaname",
  label: "转入库区:",
}, {
  prop: "momgoodsallocationname",
  label: "转入货位:",
  type: "text",
  read: true,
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
},]


/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
const pickerType = ref(1); // 1选日期  2  选出库仓库  3  入库仓库   4 5  选货位
const minDate = new Date();
const clickRow = ref<any>({});

let cangkuOpt = ref<any[]>([]);//仓库
// 货位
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
// 下拉选择事件
const onConfirm = (e: Picker) => {
  switch (pickerType.value) {
    case 1:
      headData.momdocumenttime = e.selectedValues.join('/');
      break;
    case 2:
      headData.momborrowandlendunits = e.selectedOptions[0]["id"];
      headData.momborrowandlendunitsname = e.selectedOptions[0]["momwarehousename"];
      listData.value = [];
      break;
    case 3:
      headData.momwarehouse = e.selectedOptions[0]["id"];
      headData.momwarehousename = e.selectedOptions[0]["momwarehousename"];
      break;
    case 4:
      // 转出
      clickRow.value["momtranshipmenthwname"] = e.selectedOptions[0]['name'];
      clickRow.value["momtranshipmenthw"] = e.selectedOptions[0]['id'];
      clickRow.value["momtranshipmentkq"] = e.selectedOptions[0]['reservoirAreaData'][0]["id"];
      clickRow.value["momtranshipmentkqname"] = e.selectedOptions[0]['reservoirAreaData'][0]["name"];
      break;
    case 5:
      // 转入
      clickRow.value["momgoodsallocationname"] = e.selectedOptions[0]['name'];
      clickRow.value["momgoodsallocation"] = e.selectedOptions[0]['id'];
      clickRow.value["momreservoirarea"] = e.selectedOptions[0]['reservoirAreaData'][0]["id"];
      clickRow.value["momreservoirareaname"] = e.selectedOptions[0]['reservoirAreaData'][0]["name"];
      break;
    default:
      break;
  }
  showPicker.value = false;
};
// 点击弹出货位
async function ClickCard(row: any, i: number | undefined, prop: string | undefined) {
  let houseid = "";
  if (prop === 'momtranshipmenthwname') {
    pickerType.value = 4;
    houseid = headData.momborrowandlendunits;
  } else if (prop === 'momgoodsallocationname') {
    pickerType.value = 5;
    houseid = headData.momwarehouse;
  } else { return; }
  clickRow.value = row ;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData`, {
    houseid: houseid,
    type: headData.momdocumenttype,
  })
  showPicker.value = true;
  if (res.data) {
    huoweiOpt.value = res.data;
    huoweiOpt.value.forEach((item, index: number) => { item.index = index; })
  }
}
// 卡片样式
const showCard = function (row: any) {
  if (Object.prototype.hasOwnProperty.call(row, 'check') && row.check === false) {
    return 'close-anima';
  }
  return ''
}


/* ✨ 函数 */

// 初始化
function initData(type: any, id: string) {
  const Serve = ElLoadingService({ text: "加载中，请稍候..." });
  $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => {
    cangkuOpt.value = res.data;
  });
  if (!type) {
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getMaxCode', {
      nowDate: parseTime(new Date(), '{y}{m}{d}'),
      status: headData.momdocumenttype,
    }, false).then((res) => {
      Object.assign(headData, res.data);
      headData.momwarehouse = "";
      headData.momwarehousename = "";
      Serve.close();
    })
  } else {
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id }, false).catch((err) => { Serve.close(); }).then((res) => {
      if (res.status == 200) {
        Object.assign(headData, res.data);
        res.data.details.forEach((item: any) => {
          item.momtranshipmenthw = item.momtranshipmenthw;
          item.momtranshipmentkq = item.momtranshipmentkq;
          item.momtranshipmentkqname = item.momtranshipmentkqname;
        });
        listData.value = res.data.details;
      }
      Serve.close();
    })
  }
}

// 显示物料
function showAdd() {
  if (!headData.momborrowandlendunits) {
    ElMessage.warning('请先选择仓库！');
    return;
  }
  ADD.value.initData(headData.momborrowandlendunits, listData.value);
}
// 新增物料
function Add(arr: any[]) {
  listData.value = arr;
  listData.value.forEach(v => {
    v.mommaterialid = v.id;
    v.momisspecialuse = v.momisspecialuse * 1;
    v.momquantity = v.momquantity;
    v.momtranshipmentkqname = v.momreservoirareaname;
    v.momtranshipmentkq = v.momreservoirareaid;
    v.momtranshipmenthwname = v.momgoodsallocation;
    v.momtranshipmenthw = v.momgoodsallocationid;
    v.momreservoirareaname = "";
    v.momreservoirareaid = "";
  });
}
// 选择仓库
function showHouse(type: any) {
  if (modalType.value === 0 || (modalType.value === 1 && type === 3)) {
    showPicker.value = true;
    pickerType.value = type;
  }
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
    return msg;
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = modalType.value?'1':"3";
    body.details = listData.value;
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        let msg = res.info ? "保存成功，单据编号为：" + res.info : "保存成功";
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

/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};
onMounted(() => {
  const stastus = history.state.status || 0;
  const ID = history.state.id || "";

  // 判断是新增还是编辑
  modalType.value = stastus;
  fieldConf = stastus? ref(fieldConf1) : ref(fieldConf0);

  initData(stastus, ID);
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