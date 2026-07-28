<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <div style="padding: 0 ;overflow: auto;" class="fx-fill">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" class="log-header">
            <el-col :span="24">
              <el-descriptions :column="2" border size="small" style="padding: 5px 10px;">
                <el-descriptions-item label="名称:">{{ routerQuery.mommaterialname }}</el-descriptions-item>
                <el-descriptions-item label="型号:">{{ routerQuery.mommodelnumber }}</el-descriptions-item>
                <el-descriptions-item label="申请人:">{{ routerQuery.momapplicant }}</el-descriptions-item>
                <el-descriptions-item label="班组:">{{ routerQuery.momassignmentgroup }}</el-descriptions-item>
                <el-descriptions-item label="借用数量:">{{ routerQuery.momnumber }}</el-descriptions-item>
                <el-descriptions-item label="库存数量:">{{ routerQuery.momphysicalinventory }}</el-descriptions-item>
              </el-descriptions>
            </el-col>
            <el-col :span="22" :offset="1">
              <el-form-item label="单据类型:" style="margin-bottom: 10px;">
                <el-select v-model="formData.momReplaceReturnState" placeholder="单据类型" @change="loadData"
                  style="width: 100%;">
                  <el-option label="全部" value=""></el-option>
                  <el-option label="报废" value="2"></el-option>
                  <el-option label="归还" value="1"></el-option>
                  <el-option label="更换" value="0"></el-option>
                  <el-option label="续借" value="3"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :border="true" :small="true">
          </ListCard>
          <el-row :gutter="5" class="log-header" style="margin-top: auto;" justify="center">
            <el-col :span="6">
              <el-button type="danger" size="default" @click="Action(1)" :disabled="btnAble">报 废</el-button>
            </el-col>
            <el-col :span="6">
              <el-button type="warning" size="default" @click="Action(2)" :disabled="btnAble">归 还</el-button>
            </el-col>
            <el-col :span="6" v-show="showBack">
              <el-button type="primary" size="default" @click="Action(3)" :disabled="btnAble">更 换</el-button>
            </el-col>
            <el-col :span="6">
              <el-button type="primary" size="default" @click="renew">续 借</el-button>
            </el-col>
          </el-row>
        </div>
      </div>
    </div>

    <el-drawer :title="drawerTitle" v-model="visibled" direction="btt" size="55%" modal-class="small-modal"
      :before-close="formReset">
      <el-form :model="formData" label-width="80px" class="fx-col" style="height: 100%;" ref="FORM">
        <el-form-item label="数量" prop="num">
          <el-input-number v-model="formData.num" :min="1" label="label" style="width: 100%;"></el-input-number>
        </el-form-item>
        <el-form-item label="原因" prop="replaceReason">
          <el-input type="textarea" v-model="formData.replaceReason" placeholder="原因"></el-input>
        </el-form-item>

        <div class="last-btn">
          <el-button type="primary" @click="submit" style="width: 80%;" round>确 定</el-button>
        </div>
      </el-form>

    </el-drawer>
  </div>
</template>
<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import { $get, $post } from "@/utils/request";
import { computed, onMounted, reactive, ref, } from "vue";
import { filterParmsFormat } from "@/utils/tool"
import { ElLoading, ElMessage, ElMessageBox } from "element-plus";


// 表单
const visibled = ref(false) //抽屉
const drawerTitle = ref("操作"); //抽屉标题
const drawerType = ref(0); //抽屉类型
const routerQuery = ref<any>({}); //路由传参
const showBack = ref(true); // 是否显示更换按钮
const Basicinformation: any = {
  userId: '',   //用户ID
  userName: '',    //用户名称
  ckID: '',   //仓库ID
  ckName: '', //仓库名称
  shopId: '',  //车间ID
}; // 当前用户基本信息

const FORM = ref();
let formData = reactive({
  num: 0,
  replaceReason: "",
  ckKcID: "5aec65f8-5f11-45b5-90ea-cb498dbe5b1e",
  ckKcName: "工具工装库区",
  kqid: "5aec65f8-5f11-45b5-90ea-cb498dbe5b1e",
  kqname: "工具工装库区",
  ckid: "25e72e00-e18d-446f-b947-7d8bf93544c2",
  momReplaceReturnState: "",
})

/*
1.归还数量等于借用数量 ，三个按钮都不能点2.报废数量等于借用数量，也不能点3.归还加报废数量等于用借用数量也不能点。 
momreplacenumber 已更换  momlendreturnnumber  已归还 momscrapquantity 已报废
*/
const btnAble = computed(() => {
  console.log(routerQuery.value);

  const { momnumber, momscrapquantity, momlendreturnnumber } = routerQuery.value;
  return momnumber === momscrapquantity || momnumber === momlendreturnnumber || (momscrapquantity * 1 + momlendreturnnumber * 1) === momnumber;
});


// 根据当前登录人
function getDefaultLoginPersonAndTeam() {
  return $get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam", false).then((res) => {
    if (res.data && res.data.length > 0) {
      Basicinformation.userId = res.data[0].id
      Basicinformation.userName = res.data[0].employeename
    }
  });
}
// 根据当前登录人查询仓库信息
function getDefaultCKInfo() {
  return $get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCKInfo", false).then((res) => {
    if (res.status == 200) {
      if (res.data && res.data.length > 0) {
        Basicinformation.ckid = res.data[0].id;
        Basicinformation.ckName = res.data[0].momWarehouseName;

      } else {
        ElMessage({ type: 'error', message: '暂无查询到相关仓库信息，请先配置人员辅助信息' });
      }
    }
  });
}
// 根据当前登录人查询车间信息
function getDefaultCJInfo() {
  return $get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo", false).then((res) => {
    showBack.value = true;
    if (res.data && res.data.length > 0) {
      Basicinformation.shopId = res.data[0].id || '';
      //  只有104车间的不显示更换按钮
      if (res.data.length === 1 && res.data[0].momFactoryShortName === "104") {
        showBack.value = false;
      }
    } else {
      ElMessage({ type: 'error', message: '暂无查询到相关车间信息，请先配置人员辅助信息' });
    }
  });
}



// 类型
const typeMap:any = {
  0: '更换',
  1: '归还',
  2: '报废',
  3: '续借',
}
// 列表字段
let fieldConf = [{
  label: "类型",
  prop: "momReplaceReturnState",
  format: (val: any) => { return typeMap[val]; }
}, {
  label: "数量",
  prop: "momNumber",
}, {
  label: "单位",
  prop: "momToolinaId_MomUnit",
}, {
  label: "更换原因",
  prop: "momReplaceReason",
}, {
  label: "审核状态",
  prop: "momPassOrNotPass",
  format: (val: any) => { return val == 1 ? '不通过' : (val == 0 ? '通过' : '待审核'); }
}, {
  label: "时间",
  prop: "momReplacementTime",
},]
let listData = ref([]);

/* ✨ 函数 */
// 加载
async function loadData() {
  $post("/api/dgmompt/dgmomgl/v1.0/gjgzjyhhjllist_frm/extension/filter", filterParmsFormat([
    {
      compare: 6,
      filed: "ParentID",
      value: routerQuery.value.mxid,
    }, {
      compare: 6,
      filed: "momReplaceReturnState",
      value: formData.momReplaceReturnState,
    }
  ])).then((res) => {
    listData.value = res.returnValue.result.map((item: any) => {
      return {
        momToolinaId_MomMaterialName: item.momToolinaId.momToolinaId_MomMaterialName,
        momToolinaId_MomModelNumber: item.momToolinaId.momToolinaId_MomModelNumber,
        momReplaceReturnState: item.momReplaceReturnState,
        momNumber: item.momNumber,
        momToolinaId_MomUnit: item.momToolinaId.momToolinaId_MomUnit,
        momReplaceReason: item.momReplaceReason,
        momReplacementTime: item.momReplacementTime,
        momPassOrNotPass: item.momPassOrNotPass,
      }
    });
  })
}
// 操作
function Action(type: number) {
  drawerType.value = type;
  switch (type) {
    case 1:
      drawerTitle.value = "报 废";
      if (routerQuery.value.kmomscrapquantity < 1) {
        ElMessage.warning('可报废数量为0，无需再操作！');
        return;
      }
      formData.num = routerQuery.value.kmomscrapquantity;

      break;

    case 2:
      drawerTitle.value = "归 还";
      if (routerQuery.value.kmomlendreturnnumber < 1) {
        ElMessage.warning('可归还数量为0，无需再操作！');
        return;
      }
      formData.num = routerQuery.value.kmomlendreturnnumber;
      break;

    case 3:
      if (routerQuery.value.momphysicalinventory < 1) {
        ElMessage.warning('可更换数量为0，无需再操作！');
        return;
      }
      drawerTitle.value = "更 换";
      formData.num = routerQuery.value.kmomreplacenumber;
      break;
    case 4:
      drawerTitle.value = "续 借";
      formData.num = routerQuery.value.momnumber;
      break;

    default:
      break;
  }
  visibled.value = true;
}

// 续借 提示是确认续借？然后直接调用接口
function renew() {
  ElMessageBox.confirm('是否确认续借？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/renew", {
      "jid": routerQuery.value.jid,
      "mxid": routerQuery.value.mxid,
      "momReplaceReturnState": "3",
      "kcid": routerQuery.value.kcid,
      "kcmxid": routerQuery.value.kcmxid,
      "momGoodSalLocationId": routerQuery.value.momGoodSalLocationId,
      "momReservoirAreaId": routerQuery.value.momReservoirAreaId,
      "momNumber": routerQuery.value.momnumber,
      "momWorkShopId": "3192aa47-9441-44ad-b494-87a3d17d3c9a"
    }).then((res) => {
      if (res.code == 200) {
        getParentData(routerQuery.value);
        ElMessage.success('操作成功');
      }
    })
  }).catch(() => {
    return;
  })
}
// 提交
function submit() {
  switch (drawerType.value) {
    case 1:
      if (formData.num > routerQuery.value.kmomscrapquantity) {
        ElMessage.warning(`超出最大数量${routerQuery.value.kmomscrapquantity}！`);
        return;
        break;
      }
      $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/baoFei", {
        "childId": routerQuery.value.mxid,
        "toolId": routerQuery.value.jid,
        "number": formData.num,
        "reason": formData.replaceReason,
        "kcId": routerQuery.value.kcid,
        "shopId": Basicinformation.shopId,
      }).then((res) => {
        if (res.code == 200) {
          getParentData(routerQuery.value);
          ElMessage.success('操作成功');
        }
      })

      break;

    case 2:
      if (formData.num > routerQuery.value.kmomlendreturnnumber) {
        ElMessage.warning(`超出最大数量${routerQuery.value.kmomlendreturnnumber}！`);
        return;
        break;
      }
      if (!formData.kqid) {
        ElMessage.warning('请选择库区');
        return;
        break;
      }
      $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveRKData", {
        childList: [{
          kqID: formData.kqid,
          replaceReason: formData.replaceReason,
          momNumber: formData.num,
          wlID: routerQuery.value.jid,
          "kcId": routerQuery.value.kcid,
          childId: routerQuery.value.mxid
        }],
        "ckID": Basicinformation.ckid,
        "ckName": Basicinformation.ckName,
        "type": '1',  // 0更换 1还回
        "codeNumber": "",
        "id": "",
        "momNotes": "",
        "shopId": Basicinformation.shopId,
        "userId": Basicinformation.userId,
        "userName": Basicinformation.userName,
      }).then((res) => {
        if (res.code == 200) {
          getParentData(routerQuery.value);
          ElMessage.success('操作成功');
        }
      })
      break;

    case 3:
      if (formData.num > routerQuery.value.kmomreplacenumber) {
        ElMessage.warning(`超出最大数量${routerQuery.value.kmomreplacenumber}！`);
        return;
        break;
      }
      if (!formData.ckKcID || !formData.kqid) {
        ElMessage.warning('请选择库区');
        return;
        break;
      }
      $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveRKData", {
        childList: [{
          ckKcID: formData.ckKcID,
          kqID: formData.kqid,
          replaceReason: formData.replaceReason,
          momNumber: formData.num,
          wlID: routerQuery.value.jid,
          "kcId": routerQuery.value.kcid,
          childId: routerQuery.value.mxid
        }],
        "ckID": Basicinformation.ckID,
        "ckName": Basicinformation.ckName,
        "type": '0',  // 0更换 1还回
        "codeNumber": "",
        "id": "",
        "momNotes": "",
        "shopId": Basicinformation.shopId,
        "userId": Basicinformation.userId,
        "userName": Basicinformation.userName,
      }).then((res) => {
        if (res.code == 200) {
          getParentData(routerQuery.value);
          ElMessage.success('操作成功');
        }
      })
      break;

    default:
      break;
  }
  formReset();
}

// 父级数据
function getParentData(params: any) {
  const parentID = params.jid + params.mainid;
  return $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getJYHHList", {
    "currentPage": 1,
    "pageSize": 999,
    "docStatus": "2",
    "mxId": params.mxid,
  }, false).then((res) => {
    if (res.code == 200) {
      const query = res.result.find((item: any) => item.jid + item.mainid == parentID);
      if (query) {
        query.momlendreturnnumber = query.momlendreturnnumber * 1;   //已归还数量
        query.momscrapquantity = query.momscrapquantity * 1;  //已报废数量
        query.momreplacenumber = query.momreplacenumber * 1;  //已更换数量
        // applyreturnnumber   申请还回数量
        // applyscrappingnumber  申请报废数量
        // applyreplacementnumber  申请更换数量

        query.kmomlendreturnnumber = query.momnumber - query.momscrapquantity - query.momlendreturnnumber - query.applyreturnnumber;  //可归还数量
        query.kmomscrapquantity = query.momnumber - query.momscrapquantity - query.momlendreturnnumber - query.applyscrappingnumber;  //可报废数量
        query.kmomreplacenumber = query.momnumber - query.momscrapquantity - query.momlendreturnnumber;  //可更换数量

        Object.assign(routerQuery.value, query);
        formData.momReplaceReturnState = "";
        loadData();
      } else {
        ElMessage.warning('没有查询到父级数据')
        new Error('没有上一个页面的传参');
      }
    }
  })
}


/* 默认执行 */
onMounted(() => {
  const service = ElLoading.service({ text: "加载中..." })
  Promise.all([
    getParentData(JSON.parse(history.state.params)),
    getDefaultLoginPersonAndTeam(),
    getDefaultCKInfo(),
    getDefaultCJInfo(),
  ]).then(() => {
    service.close();
  }).catch(() => {
    service.close();
  })
})

function formReset() {
  FORM.value.resetFields();
  visibled.value = false;
}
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

.log-header {
  padding: 0 10px;
  background-color: #fff;
  box-shadow: 0.02rem 0.02rem 0.04rem 0 rgba(57, 66, 100, .08);
}

.log-header .el-button {
  width: 100%;
}

.last-btn {
  margin-top: auto;
  width: 100%;
  text-align: center;
}
</style>
