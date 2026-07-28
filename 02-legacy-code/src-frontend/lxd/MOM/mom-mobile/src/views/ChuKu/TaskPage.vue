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
              <van-field v-model="headData.momjobnumber" label="工号" readonly name="momjobnumber" />
              <van-field v-model="headData.momcomponentdrawing" label="部件图号" readonly name="momcomponentdrawing" />
              <van-field v-model="headData.momapplicant" label="申请人" name="pattern" placeholder="申请人" readonly />
              <van-field v-model="headData.momreviewer" label="审核人" name="momreviewer" placeholder="审核人" readonly />
              <van-field v-model="headData.momassignmentgroup" label="所属班组" name="momassignmentgroup" placeholder="班组"
                readonly />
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
              <template #default="{ row }">
                <el-table :data="row.codeList" style="padding-bottom: 20px;" border v-show="row.codeList">
                  <el-table-column label="编码" prop="mominspectioncode" align="center"></el-table-column>
                  <el-table-column label="货位" prop="momgoodsallocation" align="center"></el-table-column>
                  <el-table-column label="数量" prop="momquantity" align="center"></el-table-column>
                </el-table>
              </template>
              <template #act_slot="{ row, index }">
                <el-button type="primary" @click="Print(row, index)">打印</el-button>
              </template>
            </FormCard>

            <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;z-index: 3;">
              <van-button round block type="primary" native-type="submit">
                确 认
              </van-button>
            </div>
          </van-form>
        </div>
      </div>
      <van-popup v-model:show="showPicker" position="bottom" style=" height:80%;overflow: hidden;" @closed="onCancel">
        <van-form @failed="onFailed" @submit="onConfirm" style="height: 100%;">
          <div class="picker-bar">
            <van-button type="primary" @click="onCancel" size="mini">
              取 消
            </van-button>
            <b><i class="tip-info">{{Row.momquantity}},{{Row.momweldingmaterialgrade}},{{Row.momspecifications}}</i>&nbsp;检验编码选择</b>
            <van-button type="primary" native-type="submit" size="mini">
              确 认
            </van-button>
          </div>
          <div class="picker-body fx-col">
            <FormCard :fieldConf="codeField" :column="2" :Data="codeData" :card-class-name="cardClass"
              @click-card="clickCodeCard">
              <template #status_slot="{ row }">
                <el-tag v-if="row.momisspecialuse === '1'" type="success" effect="dark">是</el-tag>
                <el-tag v-else type="info" effect="dark">否</el-tag>
              </template>
            </FormCard>
          </div>
        </van-form>
        <!-- 检验编码 -->
      </van-popup>
      <van-back-top bottom="0.5rem" />
    </main>
    <PrintCode :field-conf="printFieldConf" ref="PRINTCODE"> </PrintCode>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted } from "vue";
import FormCard from "@/components/FormCard.vue";
import PrintCode from "./Print.vue";
import router from "@/router";
import { deepClone, parseTime } from "@/utils/tool";
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();

interface Picker {
  selectedIndexes: number[],
  selectedOptions: any[],
  selectedValues: string[],
}
const PRINTCODE = ref();
/* ✨ 变量 */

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
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momreviewer: "", //审核人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //单据时间
  momdocumenttype: "1", //单据类型
  momnotes: "", //工单备注
  momprocessnumber: "", //工单编号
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
  label: "单位:",
  prop: "momunit",
}, {
  label: "申请数量:",
  prop: "momquantity",
}, {
  label: "发放数量:",
  prop: "momquantitytotal",
}, {
  label: "检验编码选择:",
  prop: "mominspectioncode",
  type: "text",
  read: true,
}, {
  label: "操作:",
  prop: "id",
  slot: "act_slot"
  },]

  const printFieldConf = [{
  label: "SAP编码:",
  prop: "mommaterialcode",
  span: 2,
}, {
  label: "炉号:",
  prop: "no",
  span: 2,
}, {
  label: "生产商:",
  prop: "vendor",
  span: 2,
}, {
  label: "责任人:",
  prop: "appliction",
}, {
  label: "有效期:",
  prop: "momperiodvalidity",
  format: (val: string) => val.slice(0, 10),
}, {
  label: "打印人:",
  prop: "user",
}, {
  label: "打印时间:",
  prop: "datetime",
},
]

/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);
let codeData = ref<any[]>([]); //仓库
const codeField = [{
  label: "检验编号:",
  prop: "mominspectioncode",
}, {
  label: "实物库存:",
  prop: "momavailablestock",
}, {
  label: "烘培次数:",
  prop: "mombakingcount",
}, {
  label: "是否专用:",
  prop: "momisspecialuse",
  slot: "status_slot"
}, {
  label: "工号:",
  prop: "momjobnumber",
}, {
  label: "部件号:",
  prop: "mompartno",
}, {
  label: "有效期:",
  prop: "momperiodvalidity",
  format: (val: string) => val.substring(0, 10)
}, {
  label: "库区:",
  prop: "momreservoirareaname",
}, {
  label: "货位:",
  prop: "momgoodsallocation",
}, {
  label: "出库数量:",
  prop: "momquantity",
  type: "number",
},]

// 编码选择确认事件
const onConfirm = () => {
  let weight = 0, maxWeight = 0, msg = "";// 重量
  let arr = codeData.value.filter((item: any) => {
    maxWeight = item.canreturnqty;
    if (item.check) {
      if (item.momquantity * 1 <= 0) {
        msg = "数量未输入或有误；";
      }
      weight += item.momquantity * 1;
    }

    return item.check;
  });
  if (arr.length === 0) {
    msg += "未选中数据！";
  }
  else if (isNaN(weight)) {
    msg += "输入了非法数字";
  }
  else if (weight > maxWeight) {
    msg += "出库数量总和超出！";
  }
  if (msg) {
    return ElMessage.warning(msg);
  }
  Row.value.codeList = arr;
  Row.value.momquantitytotal = Number.prototype.toFixed.call(weight, 2);

  showPicker.value = false;
};
// 设置库区
const setReservoirarea = (row: any, item: any) => {
  row.momreservoirarea = item.reservoirAreaData[0]["id"];
  row.momreservoirareaname = item.reservoirAreaData[0]["name"];
  row.momavailablestock = item.momphysicallnventory;
  row.momperiodvalidity = item.momperiodvalidity;
  row.mombakingcount = item.mombakingcount;
  row.momgoodsallocation = item.name;
  row.momgoodsallocationid = item.id;
  row.momjobnumber = item.momjobnumber;
  row.mompartno = item.mompartno;
  row.momisspecialuse = item.momisspecialuse;
}
const onCancel = (e: Picker) => {
  codeData.value = [];
  showPicker.value = false;
};
/* ✨ 函数 */
// 提交
function submitForm() {
  let msg = '';
  let flag = listData.value.some((item, index) => {
    item.momredrush = 0;
    if (!item.codeList || item.codeList.length === 0) {
      msg = `第${index + 1}行未填写检验编码！`
      return true;
    }
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.momdocumentstatus = 1;
    body.details = [];
    listData.value.forEach((item: any) => {
      if (Array.isArray(item.codeList)) {
        item.codeList.forEach((code: any) => {
          let obj = deepClone(item);
          delete obj.codeList;
          obj.momgoodsallocationname = code.momgoodsallocation;
          obj.momgoodsallocation = code.momgoodsallocationid;
          obj.momperiodvalidity = code.momperiodvalidity;
          obj.mominspectioncode = code.mominspectioncode;
          obj.momreservoirarea = code.momreservoirarea;
          obj.momreservoirareaname = code.momreservoirareaname;
          obj.momquantity = code.momquantity;
          obj.mombakingcount = code.mombakingcount;
          obj.mominitialqty = code.canreturnqty;
          obj.momjobnumber = code.momjobnumber;
          obj.momcomponentdrawing = code.mompartno;
          obj.momisspecialuse = code.momisspecialuse;
          body.details.push(obj);
        })
      }
    });
    $post("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updateInOrOutBound", body).then((res) => {
      if (res.status == 200) {
        ElNotification.success({
          title: "提示",
          message: "发放成功",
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
    res.data.details.forEach((item: any) => {
      item.momperiodvalidity = "";
    });
    listData.value = res.data.details;
    // headData.momreviewer = headData.momapplicant;
  })
}

// 打印
function Print(row: { codeList: any[], [x: string]: any }, index: number) {
  let msg = '';
  if (!row.codeList || row.codeList.length === 0) {
    msg = `第${index + 1}行未填写检验编码！`
  }
  if (msg) {
    ElMessage.warning(msg);
    return;
  }

  let arr = row.codeList.map((item, index) => {
    return {
      mommaterialname: row.mommaterialname,
      momweldingmaterialgrade: row.momweldingmaterialgrade,// 牌号
      momspecifications: row.momspecifications,//规格
      mominspectioncode:item.mominspectioncode, // 检验编码
      vendor: item.vendor, // 供应商
      batno: item.batno, // 批号
      mommaterialcode: row.mommaterialcode, // 物料编码
      momperiodvalidity: item.momperiodvalidity, // 有效期
      appliction: headData.momapplicant, // 申请人
      user: userStore.getUserName, // 当前用户
      datetime: parseTime(new Date()), // 打印时间
      no: "无",
      checkresult: true,// 是否显示时效
      momtimeliness:"", // 时效性
      id: headData.id, // 传递id到打印页面
    };
  })
  PRINTCODE.value.initData(arr, headData.id);
}

// 点击弹出选择检验编码
async function ClickCard(row: any, i: number | undefined, prop: string | undefined) {
  if (prop === 'mominspectioncode') {
    Row.value = row;
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getOutCodeData`, {
      houseId: headData.momwarehouse,
      mommaterialid: row.mommaterialid,
      momjobnumber: headData.momjobnumber,
      momcomponentdrawing: headData.momcomponentdrawing,
    })
    if (res.data.length) {
      // 将每个检验编码+货位渲染出来
      let resCodeArr: any = {};
      res.data.filter((v: any) => {
        if (!resCodeArr[v.mominspectioncode]) {
          resCodeArr[v.mominspectioncode] = true
          return true;
        }
        return false;
      }).forEach((item: any) => {
        item.check = false;
        item.canreturnqty = row.momquantity * 1;
        item.momquantity = "";
        gethuoweiOpt(item);
      })
      showPicker.value = true;
    } else {
      ElMessage.warning("暂无数据！")
    }
  }
}
/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};
// 获取货位
function gethuoweiOpt(row: any) {
  if (row.mominspectioncode) {
    $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData`, {
      houseid: headData.momwarehouse,
      type: headData.momdocumenttype,
      momisspecialuse: Row.value.momisspecialuse,
      materialid: Row.value.mommaterialid,
      code: row.mominspectioncode,
    }, false).then((res) => {
      if (Array.isArray(res.data)) {
        res.data.forEach((item: any) => {
          setReservoirarea(row, item);
          codeData.value.push(deepClone(row));
        });
      }
    })
  }
}
// 选中样式
const cardClass = (row: any) => {
  if (row.check === true) {
    return 'green slotBtm';
  } else {
    return 'slotBtm';
  }
}
//点击检验编码卡片
function clickCodeCard(row: any, i?: number) {

  // if (!Row.value.mommaterialname.includes("焊丝")) {
  //   codeData.value.forEach((item: any) => {
  //     item.check = false;
  //   });
  // }
  if (typeof i === 'number') {
    row.check = true;
  } else {
    row.check = !row.check;
  }
}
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

.tip-info {
  font-size: 14px;
  color: #909399;
}

.picker-body {
  height: 100%;
  overflow: auto;
}
</style>