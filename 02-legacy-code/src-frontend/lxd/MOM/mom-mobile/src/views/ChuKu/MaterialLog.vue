<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-form size="large" :model="formData" style="padding: 0 ;overflow: auto;" class="fx-fill" label-width="90px"
      label-position="left">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :border="true" :small="true">
            <template #default="{ row }">
              <el-table :data="row.printLog" style="padding-bottom: 20px;" border v-show="row.printLog" size="small">
                <el-table-column label="打印人" prop="momPrinter" align="center" width="130"></el-table-column>
                <el-table-column label="时间" prop="momPrintTime" align="center"></el-table-column>
              </el-table>
            </template>
          </ListCard>
        </div>
      </div>
    </el-form>
    <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;z-index: 3;" v-if="showPrintBtn">
      <el-button round type="primary" style="width: 100%;" @click="Print">
        打 印
      </el-button>
    </div>
    <PrintCode ref="PRINTCODE"> </PrintCode>

  </div>
</template>
<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import { onMounted, reactive, ref, } from "vue";
import PrintCode from "./Print.vue";
import { parseTime } from "@/utils/tool";
import { $get } from "@/utils/request";
import { ElLoadingService, ElMessage } from "element-plus";
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();


// 表单数据
const PRINTCODE = ref();
const showPrintBtn = ref(true);
const headData = ref({
  id: "", // 出库单ID
  momapplicant: "", //申请人
  momjobnumber: "", // 作业编号
  momcomponentdrawing: "", // 组件图号
  momwarehouse: "", // 仓库
  momhandledby: "", // 处理人
})
let formData = reactive({
  applicationsnumber: 0,
})

// 列表字段
let fieldConf = [
  {
    label: "物料名称",
    prop: "mommaterialname",
  }, {
    label: "牌号",
    prop: "momweldingmaterialgrade",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "单位",
    prop: "momunit",
  }, {
    label: "库区:",
    prop: "momreservoirareaname",
  }, {
    label: "货位:",
    prop: "momgoodsallocationname",
  }, {
    label: "检验编码",
    prop: "mominspectioncode",
  }, {
    label: "数量",
    prop: "momquantity",
  },]
let listData = ref<any[]>([]);
// 获取检验编码对应的厂商
// 打印  遍历列表  每个item 调用getVendor  获取厂商
function Print() {
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all(
    listData.value.map((item: any) => {
      return $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getOutCodeData`, {
        houseId: headData.value.momwarehouse,
        mommaterialid: item.mommaterialid,
        momjobnumber: headData.value.momjobnumber,
        momcomponentdrawing: headData.value.momcomponentdrawing,
      }, false).then(res => {
        const codeList = res.data || [];
        const code = codeList.find((v: any) => v.mominspectioncode === item.mominspectioncode);
        item.vendor = code?.vendor || '';
        item.batno = code?.batno || '';
      })
    })
  ).then(() => {
    let arr = listData.value.map((item, index) => {
      return {
        id: item.id,
        mommaterialname: item.mommaterialname,
        momweldingmaterialgrade: item.momweldingmaterialgrade,// 牌号
        momspecifications: item.momspecifications,//规格
        mominspectioncode: item.mominspectioncode, // 检验编码
        vendor: item.vendor, // 供应商
        batno: item.batno, // 批号
        mommaterialcode: item.mommaterialcode, // 物料编码
        momperiodvalidity: item.momperiodvalidity, // 有效期
        appliction: headData.value.momhandledby, // 申请人
        user: userStore.getUserName, // 当前用户
        datetime: parseTime(new Date()), // 打印时间
        no: "无",
        checkresult: true,// 是否显示时效
        momtimeliness: "", // 时效性
      };
    })

    // 打印成功后的回调函数
    const handlePrintSuccess = () => {
      // 查询焊材物料记录
      $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: headData.value.id }).then((res) => {
        if (res.data.details.length > 0) {
          // 更新listData
          listData.value = res.data.details;
          formatPrintLog();
          // 更新headData
          headData.value = res.data;
          listData.value.forEach((item: any) => {
            $get("/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updatePrintPersonAndTime", {
              id: item.id
            },false)
          })
        } else {
          ElMessage.warning('没有记录');
        }
      })
    };

    PRINTCODE.value.initData(arr, handlePrintSuccess);
    Serve.close();
  })
}

// 整理打印记录
function formatPrintLog() {
  listData.value.forEach((item: any) => {
    const tiem = item.momPrintTime?.split(',');
    const printer = item.momPrinter?.split(',');
    if (tiem && printer) {
      item.printLog = tiem.map((v: string, i: number) => ({
        momPrinter: printer[i],
        momPrintTime: v,
      }))
    } else {
      item.printLog = [];
    }
  })
}

/* ✨ 焊材物料记录 */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    listData.value = params.details;
    formatPrintLog();
    headData.value = params;
    showPrintBtn.value = listData.value.some((item: any) => item.mommaterialname === "焊丝");
    $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo', {}, false).then((res) => {
      if (!res.data) {
        ElMessage.error("未绑定人员辅助信息权限！");
      }
      showPrintBtn.value = showPrintBtn.value && res.data.some((f: any) => f.momFactoryShortName === "103");
    })
  }
})
</script>

<style scoped>
.btn-group {
  width: 100%;
  height: 80px;
  position: absolute;
  bottom: 0;
  left: 0;
  padding-top: 20px;
  padding-bottom: 25px;
  border-top: 1px solid rgba(57, 66, 100, .08);
}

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
</style>
