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
              :card-class-name="showCard" @click-card="ClickCard">
              <template #default="{ row }">
                <el-table :data="row.codeList" style="padding-bottom: 20px;" border v-show="row.codeList">
                  <el-table-column label="库区" prop="momreservoirareaname" align="center"></el-table-column>
                  <el-table-column label="货位" prop="momgoodsallocation" align="center"></el-table-column>
                  <el-table-column label="数量" prop="momquantity" align="center"></el-table-column>
                </el-table>
              </template>
              <template #switch_slot="{ row }">
                <el-switch v-model="row.momisspecialuse" active-text="是" inactive-text="否" :active-value="1"
                  :inactive-value="0" inline-prompt @click.stop=""
                  @change="(val: any) => { checkStatus(row, val) }"></el-switch>
              </template>
              <template #job_slot="{ row }">
                <el-input clearable v-model="row.momjobnumber" placeholder="工号"
                  :disabled="!row.momisspecialuse"></el-input>
              </template>
              <template #part_slot="{ row }">
                <el-input clearable v-model="row.momcomponentdrawing" placeholder="部件图号"
                  :disabled="!row.momisspecialuse"></el-input>
              </template>
              <template #act_slot="{ row, index }">
                <el-button type="primary" @click="Print(row, index)">打印</el-button>
              </template>
            </FormCard>

            <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;z-index:3">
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
      </van-popup>
      <!-- 货位 -->
      <van-popup v-model:show="goodsPicker" position="bottom" style=" height:55%;overflow: hidden;" @closed="onCancel">
        <van-form @failed="onFailed" @submit="onConfirmGoods" style="height: 100%;">
          <div class="picker-bar">
            <van-button type="primary" @click="onCancelGoods" size="mini">
              取 消
            </van-button>
            <el-input v-model="search" placeholder="货位筛选" style="width: 50%;">
              <template #append><el-icon @click="openCamera" style="color:#409eff ;">
                    <FullScreen />
                  </el-icon></template>
            </el-input>
            <van-button type="primary" native-type="submit" size="mini">
              确 认
            </van-button>
          </div>
          <div class="picker-body">
            <FormCard :fieldConf="goodsField" :column="2" :Data="FilterGoods" :card-class-name="cardClass"
              @click-card="cardClick">
            </FormCard>
          </div>
        </van-form>
      </van-popup>
      <van-back-top bottom="0.5rem" />
    </main>
    <AddMaterial ref="ADD" @submit="Add"></AddMaterial>
    <PrintCode :data="printInfo" ref="PRINTCODE"> </PrintCode>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { deepClone, parseTime, scanQRCode } from "@/utils/tool";
import { ElLoadingService, ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted, computed } from "vue";
import FormCard from "@/components/FormCard.vue";
import AddMaterial from "./component/AddMaterial.vue";
import router from "@/router";
import PrintCode from "./component/Print.vue";

interface Picker {
  selectedIndexes: number[],
  selectedOptions: any[],
  selectedValues: string[],
}
const ADD = ref();
const printInfo = ref("[]"); //打印信息
const PRINTCODE = ref();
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
  momdocumenttype: "0", //单据类型
  momnotes: "", //工单备注
})
let listData = ref<any[]>([
])
// 卡片字段
let fieldConf = [{
  label: "物料名称:",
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
  label: "检验编码:",
  prop: "mominspectioncode",
}, {
  label: "有效期:",
  prop: "momperiodvalidity",
}, {
  label: "工号:",
  prop: "momjobnumber",
  slot: "job_slot",
}, {
  label: "部件号:",
  prop: "momcomponentdrawing",
  slot: "part_slot",
}, {
  label: "是否专用:",
  prop: "momisspecialuse",
  slot: "switch_slot"
}, {
  label: "待入库数:",
  prop: "waaitmomquantity",
}, {
  label: "入库数量:",
  prop: "momquantity",
  type: "text",
  read: true,
}, {
  label: "操作:",
  prop: "id",
  slot: "act_slot"
},]

/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
const goodsPicker = ref(false);
const Row = ref<any>({});//点击行
const pickerType = ref(1);
const minDate = new Date();

let cangkuOpt = ref<any[]>([]);//仓库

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
    default:
      break;
  }
  showPicker.value = false;
};
const onCancel = (e: Picker) => {
  search.value = "";
  showPicker.value = false;
};
const showCard = function (row: any) {
  if (Object.prototype.hasOwnProperty.call(row, 'check') && row.check === false) {
    return 'close-anima';
  }
  return ''
}

// 打开扫码
function openCamera() {
  scanQRCode().subscribe((val:any) => { search.value = val; });
}
let goodsData = ref<any[]>([]); //仓库
let search = ref("");
let FilterGoods = computed(() => {
  if (search.value === '') {
    return goodsData.value
  }
  return goodsData.value.filter((item: any) => {
    return item.momgoodsallocation.indexOf(search.value) !== -1
  })
})
const goodsField = [
  //   {
  //   label: "库区:",
  //   prop: "momreservoirareaname",
  // }, 
  {
    label: "货位:",
    prop: "momgoodsallocation",
  }, {
    label: "数量:",
    prop: "momquantity",
    type: "number",
  },]


// 选择确认事件
const onConfirmGoods = () => {
  let sum = 0;
  let arr = goodsData.value.filter((item: any) => {
    sum += item.momquantity * 1;
    return item.check;
  });
  if (arr.length === 0) {
    return ElMessage.warning("未选中数据！");
  }
  Row.value.codeList = arr;
  Row.value.momquantity = Number.prototype.toFixed.call(sum, 2);

  goodsPicker.value = false;
};
// 选择取消
const onCancelGoods = () =>{
  search.value = "";
  goodsPicker.value = false;
}
// 选中样式
const cardClass = (row: any) => {
  if (row.check === true) {
    return 'green slotBtm';
  } else {
    return 'slotBtm';
  }
}


/* ✨ 函数 */

// 获取检验编码对应的信息
function getInspectionCode(row: any) { 
  return $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryProducerData`, {
    momInspectionCode: row.mominspectioncode,
  }).then((res) => { 
    if (res.data) {
      row.vendor = res.data.vendor;
      row.saporderno = res.data.saporderno;
    }
  })
}

// 打印
async function Print(row: { codeList: any[], [x: string]: any }, index: number) {
  let msg = '';
  if (!row.codeList || row.codeList.length === 0) {
    msg = `第${index + 1}行未填写货位数量！`
  }
  if (msg) {
    ElMessage.warning(msg);
    return;
  }


  await getInspectionCode(row);

  let arr = row.codeList.map((item, index) => {
    return {
      mommaterialname: row.mommaterialname, // 物料名称
      momweldingmaterialgrade: row.momweldingmaterialgrade,// 牌号
      momspecifications: row.momspecifications,//规格
      mominspectioncode:row.mominspectioncode, // 检验编码
      vendor: row.vendor, // 供应商
      batno: item.batno, // 批号
      mommaterialcode: row.mommaterialcode, // 物料编码
      saporderno: row.saporderno, // SAP订单号
      momperiodvalidity: row.momperiodvalidity, // 有效期
      appliction: headData.momhandledby, // 申请人
      user: headData.momhandledby, // 当前用户
      datetime: parseTime(new Date()), // 打印时间
      no: "无",
      checkresult: true,// 是否显示时效
      momtimeliness:"", // 时效性
    };
  })

  console.log("打印数据",arr);
  

  PRINTCODE.value.initData(arr);
}

// 点击弹出选择货位
async function ClickCard(row: any, i: number | undefined, prop: string | undefined) {
  if (prop === 'momquantity') {
    Row.value = row;
    // 获取货位
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData`, {
      houseid: headData.momwarehouse,
      type: headData.momdocumenttype,
      materialid: ""
    })
    if (!res.data || res.data.length === 0) {
      goodsData.value = [];
    } else if (res.status === 200 && res.data) {
      goodsData.value = res.data.map((item: any) => {
        return {
          momreservoirareaname: item.reservoirAreaData[0]["name"],
          momreservoirarea: item.reservoirAreaData[0]["id"],
          momgoodsallocation: item.name,
          momgoodsallocationid: item.id,
          momquantity: "",
        }
      });
      goodsPicker.value = true;
    }
  }
}

//点击卡片
function cardClick(row: any, i?: number) {
  if (typeof i === 'number') {
    row.check = true;
  } else {
    row.check = !row.check;
  }
}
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
    v.mommaterialid = v.id;
    v.momisspecialuse = v.momisspecialuse * 1;
    v.waaitmomquantity = v.momquantity;
    v.momquantity = "";
    if (v.momisspecialuse == 0) {
      v.momjobnumber = "";
      v.momcomponentdrawing = "";
    }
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
    if (item.momquantity > item.waaitmomquantity) {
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
    body.momdocumentstatus = '1';
    body.details = [];
    listData.value.forEach((item: any) => {
      if (Array.isArray(item.codeList)) {
        item.codeList.forEach((code: any) => {
          let obj = deepClone(item);
          delete obj.codeList;
          obj.momgoodsallocationname = code.momgoodsallocation;
          obj.momgoodsallocation = code.momgoodsallocationid;
          obj.momreservoirarea = code.momreservoirarea;
          obj.momreservoirareaname = code.momreservoirareaname;
          obj.momquantity = code.momquantity;
          obj.mombakingcount = code.mombakingcount;
          body.details.push(obj);
        })
      }
    });
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        let msg = res.info? "保存成功，单据编号为："+res.info: "保存成功";
        ElNotification.success({
          title: "提示",
          message: msg,
          duration:4000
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
    }, false).then((res) => { Object.assign(headData, res.data); headData.momreviewer = headData.momhandledby; }),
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
// 修改校验状态
function checkStatus(row: any, status: number) {
  if (!status) {
    row.momjobnumber = "";
    row.momcomponentdrawing = "";
  }
}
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