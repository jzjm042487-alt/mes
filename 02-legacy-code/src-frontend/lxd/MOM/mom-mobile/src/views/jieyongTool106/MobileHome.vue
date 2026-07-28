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
              <el-col :span="12">
              <el-input v-model="formData.momMaterialCode" @keyup.enter="confirmClick" placeholder="编码">
              </el-input>
            </el-col>
            <el-col :span="12">
              <DialogPicker :listData="selectOpt1" @submit="statusChange1" @load-data="loadData" title="借用状态"
                v-model="formData.momBorrowinglabel"></DialogPicker>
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

          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick" :show-check="checkAble"
            :card-class-name="cardClass">
            <template #default="{ row }">
              <el-row style="padding:0px 20px 10px 15px;" justify="end">
                <el-button type="primary" size="small" @click.stop="LookData(row)" v-show="formData.docStatus === '2'">详
                  情</el-button>
                <el-button type="primary" size="small" @click.stop="save(row)" v-show="formData.docStatus === '0'">确
                  认</el-button>
              </el-row>
            </template>
          </ListCard>


        </el-tab-pane>
      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onActivated, } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import DateSelect from "@/components/DateRange.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";
import { ElMessage } from "element-plus";
import { parseTime } from "@/utils/tool";
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();

const router = useRouter();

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
  "momMaterialCode": "",
  "momBorrowingStatus": "",
  "momBorrowinglabel": "",
  "docStatus": "0",//下发状态（0：待发放 1：部分发放 2：已发放）
  returnStatus: "",//归还状态
  statusLabel: "",//状态标签
  datetime: ["", ""]
})

const Tabs = [
  { name: '0', label: '待发放' },
  { name: '2', label: '已完成' },
]
const selectOpt1 = [{
  value: "1",
  label: "长借"
}, {
  value: "2",
  label: "临借"
}]
const selectOpt = [{
  value: "0",
  label: "已归还"
}, {
  value: "1",
  label: "未归还"
}, {
  value: "2",
  label: "部分归还"
}]
const statusChange1 = (val: string, label: string) => {
  formData.momBorrowingStatus = val+'';
  console.log(formData.momBorrowingStatus)
  formData.momBorrowinglabel = label;
  loadData();
}
const statusChange = (val: string, label: string) => {
  formData.returnStatus = val;
  formData.statusLabel = label;
  loadData();
}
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


// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
const fieldConf1 = [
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
    label: "库存数量:",
    prop: "momphysicalinventory",
  }, {
    label: "借用数量:",
    prop: "momnumber",
  }, {
    label: "借用/长借:",
    prop: "momborrowingstatus",
    format: (val: any) => {
      return val === '1' ? '长借' :'临借'
    }
  }, {
    label: "单据时间:",
    prop: "momdocumenttime",
    format: (val: any) => val ? val.substring(0, 10) : "",
  }, {
    label: "归还状态:",
    prop: "momlendreturnnumber",
    format: (val: any, row: any) => {
      if (row.momnumber !== 0) {
        if (row.momlendreturnnumber + row.momscrapquantity === row.momnumber) {
          return "已归还"
        } else if (row.momlendreturnnumber + row.momscrapquantity === 0) {
          return "未归还"
        } else if (row.momlendreturnnumber + row.momscrapquantity < row.momnumber) {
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
const fieldConf2 = [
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
    label: "库存数量:",
    prop: "momphysicalinventory",
  }, {
    label: "借用数量:",
    prop: "momnumber",
  }, {
    label: "借用/长借:",
    prop: "momborrowingstatus",
    format: (val: any) => val === '1' ? '长借' : '临借',
  }, {
    label: "单据时间:",
    prop: "momdocumenttime",
    format: (val: any) => val ? val.substring(0, 10) : "",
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
  const URL = formData.docStatus === '0' ? '/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getApplicationList' : '/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getJYHHList';
  let res = await $post(URL, query)
  listData.value = res.result;
  isPagination.total = res.total || 0;
}

// 确认借用
function save(row: any) {
  $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/claimConfirmation", [{
    ...row,
    applyNumber: row.momnumber,
    momNumber: row.momnumber,
  }]).then(() => {
    ElMessage.success('操作成功');
    loadData();
  })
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
  router.push({ name: 'jieyongToolLog106', state: { params: JSON.stringify(row) } })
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