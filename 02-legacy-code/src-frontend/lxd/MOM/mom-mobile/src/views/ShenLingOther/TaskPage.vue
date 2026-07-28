<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <van-form @failed="onFailed" @submit="submitForm">
            <van-cell-group inset>
              <van-field v-model="headData.momnumber" label="单据编号" name="pattern" placeholder="单据编号" readonly />
              <van-field v-model="headData.momdocumenttime" is-link readonly name="momdocumenttime" label="单据时间"
                placeholder="点击选择时间" @click="showPicker = true; pickerType = 1"
                :formatter="(val: any) => val.substring(0, 10)" />
              <van-field v-model="headData.momassignmentgroup" label="所属作业组" name="momassignmentgroup" placeholder="作业组"
                readonly />
              <van-field v-model="headData.momapplicant" label="申请人" name="pattern" placeholder="申请人" readonly />
              <van-field v-model="headData.momreviewer" label="审核人" name="momreviewer" placeholder="审核人" readonly />
              <van-field v-model="headData.momwarehousename" label="仓库" is-link readonly name="momwarehouse" required
                placeholder="点击选择仓库" @click="showPicker = true; pickerType = 2"
                :rules="[{ required: true, message: '仓库不能为空' }]" />
              <!-- <van-field v-model="headData.momjobnumber" label="工号" is-link readonly name="momjobnumber"
                placeholder="点击选择工号" @click="showPicker = true; pickerType = 3" required
                :rules="[{ required: true, message: '工号不能为空' }]" />
              <van-field v-model="headData.momprocessnumber" label="流程号" is-link readonly name="momprocessnumber"
                placeholder="请先选工号再选择流程号" @click="showPicker = true; pickerType = 5" required
                :rules="[{ required: true, message: '流程号不能为空' }]" />
              <van-field v-model="headData.momcomponentdrawing" label="部件图号" readonly name="momcomponentdrawing"
                 required :rules="[{ required: true, message: '部件图号不能为空' }]" />
              <van-field v-model="headData.momcompdrawno" label="零件图号" readonly name="momcompdrawno"
                 required :rules="[{ required: true, message: '零件号不能为空' }]" />
              <van-field v-model="headData.momweldedparts" label="焊接部位" name="momweldedparts" placeholder="请选择焊口位置" is-link
                :rules="[{ required: true, message: '焊接部位不能为空' }]" @click="showPicker = true; pickerType = 6" required readonly/> -->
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
            </FormCard>

            <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;">
              <van-button round block type="primary" native-type="submit">
                提交
              </van-button>
            </div>
          </van-form>
        </div>
      </div>
      <van-popup v-model:show="showPicker" position="bottom">
        <van-date-picker @confirm="onConfirm" @cancel="showPicker = false" :min-date="minDate"
          v-if="pickerType === 1" />
        <!-- 仓库 -->
        <van-picker :columns="cangkuOpt" @confirm="onConfirm" @cancel="showPicker = false"
          :columns-field-names="{ text: 'momwarehousename', value: 'id' }" v-if="pickerType === 2" />
        <!-- 工号 -->
        <van-picker :columns="FilterJob" @confirm="onConfirm" @cancel="onCancel"
          :columns-field-names="{ text: 'momjobnumber', value: 'momjobnumber' }" v-if="pickerType === 3">
          <template #title>
            <el-input v-model="search" style="width: 200px;" placeholder="筛选"></el-input>
          </template>
        </van-picker>
        <!-- 部件号 -->
        <van-picker :columns="FilterPart" @confirm="onConfirm" @cancel="showPicker = false" :loading="loading"
          :columns-field-names="{ text: 'momcomponentdrawing', value: 'momcomponentdrawing' }"
          v-if="pickerType === 4" >
          <template #title>
            <el-input v-model="partStr" style="width: 200px;" placeholder="筛选"></el-input>
          </template>
        </van-picker>
        <!-- 流程号 -->
        <van-picker :columns="FilterProcess" @confirm="onConfirm" @cancel="showPicker = false" :loading="loading"
          :columns-field-names="{ text: 'momprocessnumber', value: 'key' }"
          v-if="pickerType === 5" >
          <template #title>
            <el-input v-model="processStr" style="width: 200px;" placeholder="筛选"></el-input>
          </template>
        </van-picker>
        <!-- 焊接部位 -->
        <van-picker :columns="FilterDparts" @confirm="onConfirm" @cancel="onCancel" v-if="pickerType === 6">
          <template #title>
            <el-input v-model="dpartsStr" style="width: 200px;" placeholder="筛选"></el-input>
          </template>
        </van-picker>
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
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momreviewer: "", //审核人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momprocessnumber: "",//流程号
  momcompdrawno:"", //零件图号
  momdocumenttime: "", //单据时间
  momdocumenttype: "8", //单据类型
  momnotes: "", //工单备注
  momweldedparts: "", // 焊接部位
})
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
  label: "可用库存:",
  prop: "momavailablestock",
  span: 12,
}, {
  label: "数量:",
  prop: "momquantity",
  type: 'number',
  span: 12,
}, {
  label: "焊口位置:",
  prop: "momweldedparts",
  type: 'text',
  span: 12,
},]

/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
const pickerType = ref(1);
const minDate = new Date();
const loading = ref(false);

// 焊缝
const dpartsStr = ref('');
const dpartsOpt = [{
  text:"装点",
  value:"装点"
  },{
  text:"筒身环缝",
  value:"筒身环缝"
  },{
  text:"大管角焊缝",
  value:"大管角焊缝"
  }, {
  text: "小管角焊缝",
  value:"小管角焊缝",
  }, {
  text: "套管角焊缝",
  value:"套管角焊缝",
  }, {
  text: "耳板角焊缝",
  value:"耳板角焊缝",
  }, {
  text: "挡块角焊缝",
  value:"挡块角焊缝",
  }, {
  text: "附件角焊缝",
  value:"附件角焊缝",
  }, {
  text: "U型板焊接",
  value:"U型板焊接",
  }, {
  text: "集热块/测点块角焊缝",
  value:"集热块/测点块角焊缝",
  }, {
  text: "销钉角焊缝",
  value:"销钉角焊缝",
  }, {
  text: "隔板角焊缝",
  value:"隔板角焊缝",
  }, {
  text: "管接头环缝",
  value:"管接头环缝",
  }, {
  text: "T型销角焊缝",
  value:"T型销角焊缝",
  }, {
  text: "喷管环缝",
  value:"喷管环缝",
  }, {
  text: "喷管角焊缝",
  value:"喷管角焊缝",
  }, {
  text: "圆弧板与销角焊缝",
  value:"圆弧板与销角焊缝",
  }, {
  text: "圆弧板与内套筒角焊缝",
  value:"圆弧板与内套筒角焊缝",
  }, {
  text: "垫板与销角焊缝",
  value:"垫板与销角焊缝",
  }, {
  text: "垫板与内套筒角焊缝",
  value:"垫板与内套筒角焊缝",
  }, {
  text: "螺钉角焊缝",
  value:"螺钉角焊缝",
  }, {
  text: "混合管垫板角焊缝",
  value:"混合管垫板角焊缝",
  }, {
  text: "垫板与混合管角焊缝",
  value:"垫板与混合管角焊缝",
  }, {
  text: "垫板与螺钉角焊缝",
  value:"垫板与螺钉角焊缝",
  },
]
const FilterDparts = computed(() => {
  if (dpartsStr.value === '') {
    return dpartsOpt
  }
  return dpartsOpt.filter((item: any) => {
    return item.text.indexOf(dpartsStr.value) !== -1
  })
})

let cangkuOpt = ref<any[]>([]);//仓库
// 工号
let search = ref('');
let jobOpt = ref<any[]>([]);
let FilterJob = computed(() => {
  if (search.value === '') {
    return jobOpt.value
  }
  return jobOpt.value.filter((item: any) => {
    return item.momjobnumber.indexOf(search.value) !== -1
  })
})
// 部件图号
let partOpt = ref<any[]>([]);
let partStr = ref('');
let FilterPart = computed(() => {
  if (partStr.value === '') {
    return partOpt.value
  }
  return partOpt.value.filter((item: any) => {
    return item.momcomponentdrawing.indexOf(partStr.value) !== -1
  })
})

// 流程号
let processOpt = ref<any[]>([]);
let processStr = ref('');
let FilterProcess = computed(() => {
  if (processStr.value === '') {
    return processOpt.value
  }
  return processOpt.value.filter((item: any) => {
    return item.momprocessnumber.indexOf(processStr.value) !== -1
  })
})

// let userOpt = ref<any[]>([]);//人员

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
      if (!e.selectedOptions[0]) {
        headData.momjobnumber = search.value;
      } else {
        headData.momjobnumber = e.selectedOptions[0]["momjobnumber"];
        // getpartOpt();
        getProcessOpt();
      }
      headData.momprocessnumber = "";
      headData.momcomponentdrawing = "";
      break;
    case 4:
      if (!e.selectedOptions[0]) {
        headData.momcomponentdrawing = partStr.value;
      } else {
        headData.momcomponentdrawing = e.selectedOptions[0]["momcomponentdrawing"];
        getProcessOpt();
      }
      headData.momprocessnumber = "";
      break;
    case 5:
      const data = e.selectedOptions[0];
      headData.momprocessnumber = data.momprocessnumber;
      headData.momcomponentdrawing = data.momcomponentdrawing;
      headData.momcompdrawno = data.momcompdrawno;
      
      break;
    case 6:
      headData.momweldedparts = e.selectedOptions[0]["value"];
      break;
    default:
      break;
  }
  showPicker.value = false;
};
const onCancel = (e: Picker) => {
  showPicker.value = false;
  search.value = '';
  partStr.value = '';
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
  ADD.value.initData(headData.momwarehouse, headData.momjobnumber, headData.momcomponentdrawing, listData.value);
}
// 确认新增
function Add(arr: any[]) {
  listData.value = arr;
  listData.value.forEach(v => {
    v.mommaterialid = v.id;
    v.momweldedparts = "";
  });
}
// 提交
function submitForm() {
  let weight = 0, weight2 = 0;// 重量
  const arr = listData.value.filter(item => item.check);//过滤被叉掉的数据
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  let msg = '';
  let flag = arr.some((item, index) => {
    if (isNaN(item.momquantity) || item.momquantity <= 0) {
      msg = `第${index + 1}行数量填写错误！`
      return true;
    }
    if (item.momquantity > item.momavailablestock) {
      msg = `第${index + 1}行数量超出库存！`
      return true;
    }
    if (item.momquantity > item.momdistributionqtymax) {
      msg = `第${index + 1}行数量超出最大值${item.momdistributionqtymax}！`
      return true;
    }
    if (typeof item.mommaterialname === 'string' && item.mommaterialname.includes("焊条")) {
      weight += item.momquantity * 1;
      if (weight > 5) {
        msg = `焊条总重量不能超过5Kg`
        return true;
      }
    }
    if (typeof item.mommaterialname === 'string' && item.mommaterialname.includes("焊剂")) {
      weight2 += item.momquantity * 1;
      if (weight > 50) {
        msg = `焊剂总重量不能超过50Kg`
        return true;
      }
    }
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = '3';
    body.details = arr;
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        let msg = res.info ? "单据编号保存为：" + res.info : "保存成功";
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
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getMaxCode', {
      nowDate: parseTime(new Date(), '{y}{m}{d}'),
      status: headData.momdocumenttype,
    }, false).then((res) => { 
      Object.assign(headData, res.data);
      // headData.momreviewer = headData.momapplicant;
    }),
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => {
      cangkuOpt.value = res.data;
      if (!headData.momwarehouse&&res.data.length!==0) {
        headData.momwarehouse = res.data[0]["id"];
        headData.momwarehousename = res.data[0]["momwarehousename"];
      }
    }),
    getjobOpt(),
  ]).then((res) => {
    Serve.close();
  })
}
// 获取工号
async function getjobOpt() {
  let res = await $get(
    "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getJobNumbers", {}, false
  );
  if (!res.data || res.data.length === 0) {
    ElNotification.warning("未查询到工号信息");
  } else if (res.status === 200) {
    jobOpt.value = res.data;
  }
}

// 获取流程号
async function getProcessOpt() {
  loading.value = true;
  let res = await $get(
    `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getProcessNumber`, { jobnumber: headData.momjobnumber }, false
  );
  loading.value = false;
  if (!res.data || res.data.length === 0) {
    ElNotification.warning("未查询到流程号信息");
  } else if (res.status === 200) {
    processOpt.value = res.data;
    processOpt.value.forEach(v => { 
      v.key = v.momprocessnumber + v.momcomponentdrawing + v.momcompdrawno;
    });
  }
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
</style>