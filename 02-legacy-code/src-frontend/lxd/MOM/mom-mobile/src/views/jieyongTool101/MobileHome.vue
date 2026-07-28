<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.docStatus" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="(item) in Tabs">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;" v-if="formData.docStatus === '0'">
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :value="formData.datetime"></DateSelect>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.codeNumber" @keyup.enter="confirmClick" placeholder="单据编号">
                <template #append><el-icon @click="confirmClick" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;"
            v-if="formData.docStatus === '2'">
            <el-col :span="12">
              <el-input v-model="formData.momMaterialName" @keyup.enter="confirmClick" placeholder="名称">
              </el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momSpecification" @keyup.enter="confirmClick" placeholder="规格">
              </el-input>
            </el-col>
            <el-col :span="24">
              <DialogPicker :listData="selectOpt" @submit="statusChange" @load-data="loadData" :icon="true" title="归还状态"
                v-model="formData.statusLabel"></DialogPicker>
            </el-col>
          </el-row>

          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="14">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum"
                :page-size="isPagination.pageSize" layout="total, prev, pager, next ,slot" background small
                :pager-count="5" style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
            <el-col :span="8" style="padding-top: 0.05rem;" v-show="checkAble">
              <el-button type="danger" size="small" @click="Remove">删除</el-button>
              <el-button type="primary" size="small" @click="Add">新增</el-button>
            </el-col>

          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick" :show-check="checkAble"
            :card-class-name="cardClass">
            <template #title="{row}">
              <td class="el-descriptions__cell" v-show="formData.docStatus==='0'"><span class="el-descriptions__label">单据编号:</span><span class="el-descriptions__content"><span data-v-36615593="">{{row.momcodenumber?row.momcodenumber.substring(0,14):""}}<span class="eg">{{ row.momcodenumber?row.momcodenumber.substring(14):"" }}</span></span></span></td>
            </template>
            <template #default="{row}">
              <el-row style="padding:0px 20px 10px 15px;" justify="space-between" >
                <td class="el-descriptions__cell" ><span class="el-descriptions__label">单据时间:</span><span class="el-descriptions__content"><span data-v-36615593="" style="word-break: break-all;">
                  {{row.momdocumenttime.substring(0, 10)}}
                </span></span></td>
                <el-button type="primary" size="small" @click.stop="LookData(row)" v-show="formData.docStatus==='2'">详 情</el-button>
              </el-row>
            </template>
          </ListCard>


        </el-tab-pane>
      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onActivated } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import DateSelect from "@/components/DateRange.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";
import { ElMessage, ElMessageBox } from "element-plus";
import { parseTime } from "@/utils/tool";
import { useUserStore } from "@/stores/user";

const router = useRouter();
const userStore = useUserStore();

/* ✨ 默认执行函数 */
onActivated(() => {
  isPagination.pageNumber = 1;
  loadData()
});


// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  isPagination.pageNumber = 1;
  loadData();
}
const checkAble = computed(() => {
  return formData.docStatus == '0'
})
// 表单值
let formData = reactive<any>({
  "momMaterialName": "", // 名称
  "toolType": "", // 类型
  "momApplicant": "",//申请人
  "teamGroup": "",//所属作业组
  "codeNumber": "",//单据编号
  "momSpecification": "",//规格
  "docStatus": "0",//下发状态（0：待发放 1：部分发放 2：已发放）
  returnStatus: "",//归还状态
  statusLabel: "",//状态标签
  datetime: ["", ""]
})

const Tabs = [
  { name: '0', label: '待发放' },
  { name: '2', label: '已完成' },
]
// 分页器
const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
// 页数
let pageNum = computed({
  get() {
    return isPagination.pageNumber;
  },
  set(val: number) {
    if (isPagination.pageNumber == val) {
      return;
    }
    isPagination.pageNumber = val;
    loadData();
  }
})
const selectOpt = [ {
  value: "0",
  label: "已归还"
}, {
  value: "1",
  label: "未归还"
}, {
  value: "2",
  label: "部分归还"
  }]

const statusChange = (val: string, label: string) => {
  formData.returnStatus = val;
  formData.statusLabel = label;
  loadData();
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf1 = [
  {
  label: "名称:",
  prop: "mommaterialname",
}, {
  label: "型号:",
  prop: "mommodelnumber",
}, {
  label: "申请人:",
  prop: "momapplicant",
}, {
  label: "班组:",
  prop: "momassignmentgroup",
}, {
  label: "借用数量:",
  prop: "momnumber",
}, {
  label: "库存数量:",
  prop: "momphysicalinventory",
}, {
label: "归还状态:",
prop: "applyreturnnumber",
format: (val: any, row: any) => {
  if (row.momnumber !== 0) {
    if (row.momlendreturnnumber + row.momscrapquantity === row.momnumber) {
      return "已归还"
    } else if (row.momlendreturnnumber + row.momscrapquantity === 0) { 
      return "未归还"
    } else if(row.momlendreturnnumber + row.momscrapquantity < row.momnumber) {
      return "部分归还"
    }
  }
  return ""
  },
}, {
  label: "唯一编号:",
  prop: "momuniquenumber",
}, {
  label: "备注:",
  prop: "momnotes",
}, {
  label: "物料编码:",
  prop: "mommaterialcode",
},]

let fieldConf2 = [
  {
  label: "名称:",
  prop: "mommaterialname",
}, {
  label: "型号:",
  prop: "mommodelnumber",
}, {
  label: "申请人:",
  prop: "momapplicant",
}, {
  label: "班组:",
  prop: "momassignmentgroup",
}, {
  label: "借用数量:",
  prop: "momnumber",
}, {
  label: "库存数量:",
  prop: "momphysicalinventory",
},]
const fieldConf = computed(() => {
  if (formData.docStatus === '2') {
    return fieldConf1
  } else {
    return fieldConf2
  }
})
// 查询
async function loadData() {
  let query: any = {
    ...formData,
    endTime: parseTime(formData.datetime[1]),
    startTime: parseTime(formData.datetime[0]),
    currentPage: isPagination.pageNumber,
    pageSize: isPagination.pageSize,
  };
  query.momApplicant = userStore.getUserName;
  const URL = formData.docStatus === '0'? '/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getApplicationList' : '/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getJYHHList';
  let res = await $post(URL, query)
  listData.value = res.result;
  isPagination.total = res.total || 0;
}

// 点击卡片
function Add() {
  router.push({ name: 'jieyongToolTask101' })
}

// 删除
function Remove() {
  const ids: string[] = [];
  listData.value.some((v: any) => { if (v.check) { ids.push(v.mxid) } });
  if (ids.length === 0) {
    return ElMessage.warning('未选中数据');
  }
  ElMessageBox.confirm('是否确认删除选中数据？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/deleteApplicationData",
      ids
    );
    if (res.code == 200) {
      ElMessage.success('删除成功');
      loadData();
    }
  }).catch(() => { })
}
// 点击
async function cardClick(row: any) {
  if (formData.docStatus == '2') {
  } else {
    row.check = !row.check;
  }
}
// 查看详情
async function LookData(row: any) {
    router.push({ name: 'jieyongToolLog101', state: { params: JSON.stringify(row) } })
}

const cardClass = (row: any) => {
  if (row.check) {
    return 'green slotBtm';
  }
  return 'slotBtm';
}
// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.datetime = range;
  loadData();
}

function tabChange(tab: string) {
  formData.docStatus = tab;
  loadData()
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