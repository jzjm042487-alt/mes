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
              <van-field v-model="headData.momclaimtype" label="申领类型" is-link readonly name="momclaimtype" required
                placeholder="申领类型" @click="showPicker = true; pickerType = 6"
                :rules="[{ required: true, message: '申领类型不能为空' }]" />
              <van-field v-model="headData.momassignmentgroup" label="所属作业组" name="momassignmentgroup" placeholder="作业组"
                readonly />
              <van-field v-model="headData.momapplicant" label="申请人" name="pattern" placeholder="申请人" readonly />
              <van-field v-model="headData.momreviewer" label="审核人" name="momreviewer" placeholder="审核人" readonly />
              <van-field v-model="headData.momwarehousename" label="仓库" is-link readonly name="momwarehouse" required
                placeholder="点击选择仓库" @click="showPicker = true; pickerType = 2"
                :rules="[{ required: true, message: '仓库不能为空' }]" />
              <van-field v-model="headData.momjobnumber" label="工号" is-link readonly name="momjobnumber"
                placeholder="点击选择工号" @click="showPicker = true; pickerType = 3" required
                :rules="[{ required: true, message: '工号不能为空' }]" />
              <van-field v-model="headData.momcomponentdrawing" label="部件图号" is-link readonly name="momcomponentdrawing"
                placeholder="请先选工号再选择部件图号" @click="showPicker = true; pickerType = 4"/>
              <van-field v-model="headData.momweldedparts" label="焊接部位" name="momweldedparts" placeholder="请选择焊口位置" is-link
              :rules="[{ required: true, message: '焊接部位不能为空' }]" @click="showPicker = true; pickerType = 5" required readonly/>
              <van-field v-model="headData.momWps" label="WPS号" name="momWps" placeholder="WPS号"  />
              <van-field v-if="showWeldFields" v-model="headData.momProcessNo" label="工序序号" name="momProcessNo" placeholder="工序序号"  />
              <van-field v-if="showWeldFields" v-model="headData.momProcessContent" label="工序内容" name="momProcessContent" placeholder="工序内容"  />
              <van-field v-if="showWeldFields" v-model="headData.momWeldNumber" label="焊缝编号" name="momWeldNumber" placeholder="焊缝编号"  />
              <div class="staff-select" v-if="showWeldFields" >
                <div class="staff-select-content">
                  <span class="staff-select-content-label">选择施焊人</span>
                  <el-icon class="staff-select-content-icon"><ArrowDownBold /></el-icon>
                  <span class="staff-select-content-value">{{ implementWelderNames }}</span>
                </div>
                <DialogPicker :loading="implementWelderLoad" :listData="implementWelderOpt" @submit="setImplementWelderOpt"
                  title="施焊人" v-model="implementWelderIds" :show-label="true" :cancle="true" :type="'checkbox'"
                  :filter="true" :is-mask="true"></DialogPicker>
              </div>
              <van-field v-model="headData.momnotes" rows="2" autosize label="备注" type="textarea" maxlength="120"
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
            <div style="padding: 1rem 0;"></div>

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
        <!-- 焊接部位 -->
        <van-picker :columns="FilterDparts" @confirm="onConfirm" @cancel="onCancel" v-if="pickerType === 5">
          <template #title>
            <el-input v-model="dpartsStr" style="width: 200px;" placeholder="手动输入"></el-input>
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
        <!-- 申领类型 -->
        <van-picker :columns="FilterType" @confirm="onConfirm" @cancel="showPicker = false" :loading="loading"
          v-if="pickerType === 6" >
          <template #title>
            <el-input v-model="partStr" style="width: 200px;" placeholder="筛选"></el-input>
          </template>
        </van-picker>
      </van-popup>
      <van-back-top bottom="0.5rem" />
    </main>
    <AddMaterial ref="ADD" @submit="Add"></AddMaterial>
  </div>
</template>

<script setup lang="ts">
import { $get, $post, $put } from "@/utils/request";
import { parseTime } from "@/utils/tool";
import { ElLoadingService, ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted, computed } from "vue";
import FormCard from "@/components/FormCard.vue";
import AddMaterial from "./component/AddMaterial.vue";
import router from "@/router";
import { useRoute } from "vue-router";
import { filterParmsFormat } from "@/utils/tool";
import { useUserStore } from "@/stores/user";
import DialogPicker from "@/components/DialogPicker.vue";

const route = useRoute();
const userStore = useUserStore();

const showWeldFields = computed(() => {
  return userStore.factoryList.some(f => f.momFactoryShortName === '104');
});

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
  momclaimtype: "", // 申领类型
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
  momdocumenttime: "", //单据时间
  momdocumenttype: "1", //单据类型
  momnotes: "", //工单备注、
  weldname: "",// 牌号
  momweldedparts: "", //焊接部位
  momWps: "", // WPS号
  momProcessNo: "", // 工序序号
  momProcessContent: "", // 工序内容
  momWeldNumber: "", // 焊缝编号
  momTransferCardNumber: "", // 流转卡号
})
let listData = ref<any[]>([
])
// 卡片字段
interface FieldConfItem {
  label: string;
  prop: string;
  span: number;
  type?: string;
}
const fieldConf = computed((): FieldConfItem[] => {
  const baseFields: FieldConfItem[] =  [{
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

if (showWeldFields.value) {
    baseFields.splice(5, 0, {
      label: "检验编号:",
      prop: "mominspectioncode",
      span: 12,
    });
  }
  return baseFields;
 })

/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
const pickerType = ref(1);
const loading = ref(false);

const minDate = new Date('2024-01-01');
let cangkuOpt = ref<any[]>([]);//仓库
const dpartsStr = ref('');
const dpartsOpt = ref<any[]>([])
const FilterDparts = computed(() => {
  if (dpartsStr.value === '') {
    return dpartsOpt.value
  }
  return dpartsOpt.value.filter((item: any) => {
    return item.text.indexOf(dpartsStr.value) !== -1
  })
})

// 申领类型 6
const typeStr = ref('');
const typeOpt = ref<any[]>([])
const FilterType = computed(() => {
  if (typeStr.value === '') {
    return typeOpt.value
  }
  return typeOpt.value.filter((item: any) => {
    return item.text.indexOf(typeStr.value) !== -1
  })
})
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
// 实施焊接人
const implementWelderOpt = ref<any[]>([]);
const implementWelderLoad = ref(false);
const implementWelderIds = ref<string>("");
const implementWelderNames = ref<string>("");
function getImplementWelderOpt() {
  return $get("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getTeam104Members").then((res) => {
    implementWelderOpt.value = res.data;
    implementWelderOpt.value.forEach(v => {
      v.label = v.userName + ' - ' + v.teamName;
      v.value = v.userId + ' - ' + v.teamName;
    })
  })
}
// 设置焊接人
function setImplementWelderOpt(data:any[], label:string[]) {
  implementWelderNames.value = label.join(',');
}

// let userOpt = ref<any[]>([]);//人员

// 下拉选择事件
const onConfirm = (e: Picker) => {
  switch (pickerType.value) {
    case 1:
      headData.momdocumenttime = e.selectedValues.join('-');
      break;
    case 2:
      headData.momwarehouse = e.selectedOptions[0]["id"];
      headData.momwarehousename = e.selectedOptions[0]["momwarehousename"];
      listData.value = [];
      break;
    case 3:
      if (!e.selectedOptions[0]) {
        headData.momjobnumber = search.value;
        headData.momcomponentdrawing = "";
      } else {
        headData.momjobnumber = e.selectedOptions[0]["momjobnumber"];
        headData.momcomponentdrawing = "";
        getpartOpt();
      }
      break;
    case 4:
      if (!e.selectedOptions[0]) {
        headData.momcomponentdrawing = partStr.value;
      } else {
        headData.momcomponentdrawing = e.selectedOptions[0]["momcomponentdrawing"];
      }
      break;
    case 5:
      if (dpartsStr.value) {
        // 未进行选择
        headData.momweldedparts = dpartsStr.value;
      } else {
        headData.momweldedparts = e.selectedOptions[0]["value"];
      }
      dpartsStr.value = '';
      break;
    case 6: 
      headData.momclaimtype = e.selectedOptions[0]["value"];
      typeStr.value = '';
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
async function showAdd() {
  if (!headData.momwarehouse) {
    ElMessage.warning('请先选择仓库！');
    return;
  }
  let weldingFillerMetalType = '';
  // 如果是104的且momWps号有值，就去查询一个初始的牌号过滤值
  if (showWeldFields.value && headData.momWps) {
    let res = await $get("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryWeldingMaterialByWps", {
      wpsNumber: headData.momWps
    });
    if (res.data && res.data.length > 0) {
      weldingFillerMetalType = res.data.map((item: any) => item.weldingFillerMetalType).join(',');
    }
  }
  ADD.value.initData({
    houseId: headData.momwarehouse,
    momjobnumber: headData.momjobnumber,
    momcomponentdrawing: headData.momcomponentdrawing,
    select: listData.value,
    weldname: headData.weldname,
    momwarehousename: headData.momwarehousename,
    weldingFillerMetalType
  });
}
// 确认新增
function Add(arr: any[]) {
  listData.value = arr;
  listData.value.forEach(v => {
    v.mommaterialid = v.id;
    v.momweldedparts = "";
    v.taskId = headData.taskId;
    // 根据物料名称确定类型，用于后续验证特殊组合
    if (typeof v.mommaterialname === 'string') {
      if (v.mommaterialname.includes("焊剂")) {
        v.materialType = "焊剂";
      } else if (v.mommaterialname.includes("焊丝")) {
        v.materialType = "焊丝";
      } else if (v.mommaterialname.includes("焊带")) {
        v.materialType = "焊带";
      } else {
        v.materialType = "其他";
      }
    } else {
      v.materialType = "其他";
    }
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
  // 104必须选择部件图号 headData.momcomponentdrawing
  if (showWeldFields.value && !headData.momcomponentdrawing) {
    ElMessage.warning('请先选择部件图号！');
    return;
  }
  
  // 验证是否选择的数据属于同一牌号或者是特殊组合
  let flag = false;//是否同一牌号
  let onlycode: string = '';// 牌号
  let specialArr: any[] = [];// 物料类型集合
  
  // 收集物料类型
  arr.forEach(item => {
    if (!specialArr.includes(item.materialType)) {
      specialArr.push(item.materialType);
    }
  });
  
  // 检查是否是特殊组合（焊剂+焊丝 或 焊剂+焊带）
  const isSpecialCombination = specialArr.length === 2 && 
                              specialArr.includes('焊剂') && 
                              (specialArr.includes('焊丝') || specialArr.includes('焊带'));
  
  // 如果不是特殊组合，检查是否同一牌号
  if (!isSpecialCombination) {
    flag = arr.some(item => {
      if (onlycode === '') {
        onlycode = item.momweldingmaterialgrade;
      } else if (item.momweldingmaterialgrade !== onlycode) {
        return true;
      }
      return false;
    });
    
    if (flag) {
      ElMessage.warning("只能选择同种牌号的物料");
      return;
    }
  }
  let msg = '';
  let maxWeight = 5;
  if (showWeldFields.value) {
    if (!headData.momcomponentdrawing) {
      msg = '请先选择部件图号！';
    }
    if (implementWelderNames.value === '') {
      msg = '请先选择施焊人！';
    }
    maxWeight = 5 * implementWelderIds.value.split(',').length;
  }
  arr.some((item, index) => {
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
      // 每有一个施焊人，重量上限加5
      if (weight > maxWeight) {
        msg = `焊条总重量不能超过${ maxWeight }Kg`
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
  if (msg !== '') {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = '11';
    body.details = arr;
    const ids = implementWelderIds.value.split(',').map(item => item.split(' - ')[0]);
    const names = implementWelderNames.value.split(',').map(item => item.split(' - ')[0]);
    body.momWelderId = ids.join(',');
    body.momWelderName = names.join(',');
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        let msg = res.info ? "单据编号保存为：" + res.info : "保存成功";
        ElNotification.success({
          title: "提示",
          message: msg,
          duration: 4000
        });
        $get("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/sendMaterialApplyMessage",false)
        router.go(-1);
      }
    })
  }
}
// 初始化
function initData() {
  const params = route.query;
  
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getMaxCode', {
      nowDate: parseTime(new Date(), '{y}{m}{d}'),
      status: headData.momdocumenttype,
    }, false).then((res) => {
      Object.assign(headData, res.data);
      headData.weldname = (params.weldname === 'null' || undefined) ? "" : params.weldname;
      headData.momweldedparts = (params.method === 'null' || undefined) ? "" : params.method;
      headData.momjobnumber = params.jobNo || "";
      headData.momcomponentdrawing = params.partNo || "";
      headData.taskId = params.taskId || "";
      headData.momWps = params.momzcwjandhc || "";
      headData.momProcessNo = params.momProcessNo || "";
      headData.momProcessContent = params.momProcessContent || "";
      headData.momWeldNumber = params.momWeldNumber === 'null' ? "" : (params.momWeldNumber || "");
      if (headData.taskId) {
        getFlowCardOpt();
      }
    }),
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => {
      cangkuOpt.value = res.data;
      if (params.wareHouseList && typeof params.wareHouseList === 'string') {
        cangkuOpt.value = JSON.parse(params.wareHouseList);
        cangkuOpt.value = cangkuOpt.value.filter((item: any) => item.momwarehousename.includes('焊材'))
      }
      if (!headData.momwarehouse && cangkuOpt.value.length !== 0) {
        headData.momwarehouse = cangkuOpt.value[0]["id"];
        headData.momwarehousename = cangkuOpt.value[0]["momwarehousename"];
      }
    }),
    getjobOpt(),
    getTypeOpt(),
    getWeldPartsOpt(),
    getImplementWelderOpt()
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
// 获取部件图号
async function getpartOpt() {
  loading.value = true;
  let res = await $get(
    `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getPartDrawNo`, { jobnumber: headData.momjobnumber }, false
  );
  loading.value = false;
  if (!res.data || res.data.length === 0) {
    ElNotification.warning("未查询到部件图号信息");
  } else if (res.status === 200) {
    partOpt.value = res.data;
  }
}
// 查询流转卡号
function getFlowCardOpt() { 
  $get("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryTransferCardAndWeldingPart", {
    taskId: headData.taskId,
    processNo: headData.momProcessNo,
    weldingNo: headData.momWeldNumber
  }).then(res => {
    headData.momTransferCardNumber = res.data.transferCard;
    headData.momweldedparts = res.data.weldingPart
  })
}

// 获取申领类型
async function getTypeOpt() {
  const query = filterParmsFormat([
      { compare: 6, filed: "DictionaryNumber", value: "SLLX" },
    ])
  let idres = await $post('/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/filter', query)
  const id = idres.returnValue?.result[0]?.id || "";
  let res = await $put(
    `/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/${id}`, 
    {
      "dataChange": [],
      "variableChange": null
    }, false
  );
  if (res.returnValue && res.returnValue.dgmomglhqyzdsjs) {
    typeOpt.value = res.returnValue.dgmomglhqyzdsjs.sort((a: any, b: any) => a.dictionarySort.localeCompare(b.dictionarySort))
    .map((item: any) => {
      return {
        text: item.dictionaryKey,
        value: item.dictionaryKey
      }
    });
    headData.momclaimtype = typeOpt.value[0].text;
  } else {
    typeOpt.value = [];
    headData.momclaimtype = "";
  }
}

// 获取焊接部位列表
async function getWeldPartsOpt() {
  const cjres = await $get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo")
  if (cjres.data) {
    const cj = cjres.data[0].momFactoryShortName || "";
    const query = filterParmsFormat([
        { compare: 6, filed: "DictionaryNumber", value: `HF${cj}` },
      ])
    let idres = await $post('/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/filter', query)
    const id = idres.returnValue?.result[0]?.id || "";
    if (id === "") {
      ElMessage.warning("未查询到焊接部位信息");
      dpartsOpt.value = [];
      headData.momweldedparts = "";
      return;
    }
    let res = await $put(
      `/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/${id}`, 
      {
        "dataChange": [],
        "variableChange": null
      }, false
    );
    if (res.returnValue && res.returnValue.dgmomglhqyzdsjs) {
      dpartsOpt.value = res.returnValue.dgmomglhqyzdsjs.sort((a: any, b: any) =>{
        let Noa = String(a.dictionarySort), Nob = String(b.dictionarySort);
         return Noa.localeCompare(Nob)
        })
      .map((item: any) => {
        return {
          text: item.dictionaryKey,
          value: item.dictionaryKey
        }
      });
    } else {
      dpartsOpt.value = [];
      headData.momweldedparts = "";
    }
  } else {
    ElMessage.warning("未查询到焊接部位信息");
  }
}

/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};

// 重置字段
function resetFields() {
  // 重置headData所有字段为初始值
  Object.assign(headData, {
    momhandledbyid: "",
    momdocumentstatus: "1",
    momclaimtype: "",
    id: "",
    momnumber: "",
    momwarehousingunit: "",
    momwarehouse: "",
    mombranch: "",
    momassignmentgroup: "",
    momhandledby: "",
    momapplicant: "",
    momreviewer: "",
    momjobnumber: "",
    momcomponentdrawing: "",
    momdocumenttime: "",
    momdocumenttype: "1",
    momnotes: "",
    weldname: "",
    momweldedparts: "",
    momWps: "",
    momProcessNo: "",
    momProcessContent: "",
    momWeldNumber: "",
    momTransferCardNumber: "",
  });
  implementWelderIds.value = "";
  implementWelderNames.value = "";
  // 清空物料明细数据
  listData.value = [];
}


onMounted(() => {
  resetFields();
  initData();
})
</script>

<style scoped>
.el-tab-pane {
  padding-top: 10px;
}
.staff-select {
  position: relative;
}
.staff-select-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0.1rem 0.16rem;
  flex-wrap: wrap;
}
.staff-select-content-label {
  width: 40%;
  text-align: left;
}
.staff-select-content-icon {
  width: 40%;
  justify-content: flex-end;
}
.staff-select-content-value {
  width: 100%;
  margin-top: 0.1rem;
  border: 1px dashed;
}
</style>