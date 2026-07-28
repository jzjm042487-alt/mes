<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="el-tabs fill-tabs" stretch style="height: 100%;">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.momjobnumber" @keyup.enter="confirmClick" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momcomponentdrawing" @keyup.enter="confirmClick"
                placeholder="部件图号"></el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :value="formData.momDocumentTime"></DateSelect>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momnumber" @keyup.enter="confirmClick" placeholder="单据编号">
              </el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DialogPicker :listData="teamOptions" @submit="confirmClick" title="职务" :cancle="true"
                v-model="formData.isTeamLeader" :filter="true" @loadData="confirmClick" :show-label="true">
              </DialogPicker>
            </el-col>
            <el-col :span="12">
              <DialogPicker :listData="groupOptions" @submit="confirmClick" title="班组" :icon="true"
                v-model="formData.momAssignmentGroup" :filter="true" @loadData="confirmClick">
              </DialogPicker>
            </el-col>
          </el-row>

          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="18">
            </el-col>
            <el-col :span="6" style="padding-top: 0.05rem;" >
              <el-button type="primary" size="small" @click="ApprovalPass">审批通过</el-button>
            </el-col>

          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick"
            :show-check="true" :card-class-name="cardClass">
            <template #default="{ row }">
              <el-row style="padding:0px 20px 10px 0px;" justify="end">
                <el-button type="primary" size="small" @click.stop="LookData(row)">详 情</el-button>
              </el-row>
            </template>
            <template #title="{ row }">
              <td class="el-descriptions__cell"><span class="el-descriptions__label">单据编号:</span><span
                  class="el-descriptions__content"><span data-v-36615593="">{{ row.momnumber.substring(0, 13) }}<span
                      class="eg">{{ row.momnumber.substring(13) }}</span></span></span></td>
            </template>
          </ListCard>


        </div>
      </div>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, computed } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import DateSelect from "@/components/DateRange.vue";
import { $get, $post } from '@/utils/request'
import { reactive } from "vue";
import { ElMessage, ElMessageBox } from "element-plus";
import { filterParmsFormat, parseTime } from "@/utils/tool";
import DialogPicker from "@/components/DialogPicker.vue";
import { useUserStore } from "@/stores/user";

const router = useRouter();
const userStore = useUserStore();

const showWeldFields = computed(() => {
  return userStore.factoryList.some(f => f.momFactoryShortName === '104');
});
/* ✨ 默认执行函数 */
onActivated(() => {
  formData.momapplicant = userStore.userInfo.name;
  $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/deletedData/1/3/${parseTime(new Date(), '{y}-{m}-{d}')}`)
  loadData();
  getGroupOptions();
});

// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  loadData();
}
// 表单值
let formData = reactive<any>({
  momnumber: "", //单据编号
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编码
  momweldingmaterialgrade: "", //焊材牌号
  mominspectioncode: "", //检验编码
  momwarehouse: "", //出出库仓库
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momassignmentgroup: "", //所属班组
  momjobnumber: "", //工号
  momcomponentdrawing: "", //部件图号
  momdocumentstatus: "11", //单据状态
  momdocumenttype: "1",//出库类型
  momspecifications: "", //规格
  momDocumentTime: ["", ""],
  shopId: "", //车间ID
  momAssignmentGroup: "", //所属班组
  isTeamLeader: "", //
})


const statusOpt = ["草稿", "已完成", "已红冲", "待出库"]

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])

// 卡片字段
interface FieldConfItem {
  label: string;
  prop: string;
  type?: string;
  format?: Function;
  span?: number;
}
const fieldConf = computed((): FieldConfItem[] => {
  const baseFields: FieldConfItem[] = [{
  label: "单据时间:",
  prop: "momdocumenttime",
  format: (val: string) => val.substring(0, 10)
}, {
  prop: "momjobnumber",
  label: "工号:",
}, {
  prop: "momcomponentdrawing",
  label: "部件图号:"
}, {
  label: "单据状态:",
  prop: "momdocumentstatus",
  format: (val: number) => statusOpt[val]
}, {
  label: "申请人:",
  prop: "momapplicant",
}, {
  label: "班组:",
  prop: "momassignmentgroup",
  },]

  if (showWeldFields.value) {
    // 增加4个字段  工序序号 momProcessNo   工序内容 momProcessContent  焊接编码 momWeldNumber   WPS号 momWps
    baseFields.push({
      label: "流转卡号:",
      prop: "momTransferCardNumber",
      span: 2,
    })
    baseFields.push({
      label: "WPS号:",
      prop: "momWps",
      span: 2,
    })
    baseFields.push({
      label: "工序序号:",
      prop: "momProcessNo",
      span: 2,
    })
    baseFields.push({
      label: "工序内容:",
      prop: "momProcessContent",
      span: 2,
    })
  }
  return baseFields;
 })


// 身份
const teamOptions = ref<any[]>([
  {
    label: "普通焊工",
    value: 0
  },
  {
    label: "班组长",
    value: 1
  }
]); 
// 查询
async function loadData() {
  let query: any = {
  };
  Object.assign(query, formData);
  if (formData.momDocumentTime[0] === "") {
    query.momDocumentTime = null;
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/materialApprovalDataApp', query)
  listData.value = res.data;
}

// 根据当前登录人查询车间、班组信息
const groupOptions = ref<any[]>([]); // 班组下拉选项
function getGroupOptions() {
  formData.shopId = "";
  groupOptions.value = [];
  $get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo", false).then((res) => {
    if (res.data && res.data.length > 0) {
      formData.shopId = res.data.map((item: any) => item.id);
      // 获取班组列表
      const query = filterParmsFormat([{
        compare: 0,
        filed: "MomAssociatedFactory.MomAssociatedFactory",
        value: formData.shopId,
        multiple: true,
      }])
      $post('/api/dgmompt/dgmomgl/v1.0/bzgllist_frm/extension/filter', query, false).then((res: any) => {
        if (res.returnValue.result) {
          groupOptions.value = res.returnValue.result.map((item: any) => {
            return {
              label: item.momTeamName,
              value: item.momTeamName,
            }
          });
        }
      })
    }
  });
}

// 审批通过
function ApprovalPass(row: any) {
  const ids: string[] = [];
  listData.value.some((v: any) => { if (v.check) { ids.push(v.id) } });
  if (ids.length === 0) {
    return ElMessage.warning('未选中数据');
  }
  ElMessageBox.confirm(`是否确认审批通过${ids.length}条数据？`, '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    let res = await $get(
      "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updateMaterialApprovalStatus",
      { id: ids.join(',') }
    );
    if (res.status == 200) {
      ElMessage.success('操作成功');
      loadData();
    }
  }).catch(() => { })
}

// 查看详情
async function LookData(row: any) {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: row.id })
  if (res.status == 200 && res.data.details.length > 0) {
    router.push({ name: 'MaterialLog', state: { params: JSON.stringify(res.data.details) } });
  } else {
    ElMessage.warning('没有记录');
  }
}
//点击卡片
function cardClick(row: any) {
  row.check = !row.check;
}
// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.momDocumentTime = range;
  loadData();
}

const cardClass = (row: any) => {
  if (row.check) {
    return 'green slotBtm';
  } else {
    return 'slotBtm';
  }
}
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>