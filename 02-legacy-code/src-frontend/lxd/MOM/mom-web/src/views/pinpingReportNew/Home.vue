<template>
  <div class="web-body-bg fx-col" style="height: 100%;min-width: 1024px;">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="FormData" :field-conf="fieldConf" @submit="submitForm" :line="true">
        <template #job_slot>
          <el-input v-model="FormData.momJobNumber" placeholder="工号">
            <template #suffix><el-icon class="show-more-icon" @click="FilterPart">
                <More />
              </el-icon></template>
          </el-input>
        </template>
        <template #part_slot>
          <el-input v-model="FormData.momPartsDrawingNumber" placeholder="部件图号">
            <template #suffix><el-icon class="show-more-icon" @click="FilterPart">
                <More />
              </el-icon></template>
          </el-input>
        </template>
        <template #workcenter_slot>
          <el-input v-model="FormData.workcenter" placeholder="区域" :disabled="true">
          </el-input>
        </template>
        <template #status_slot>
          <el-select v-model="FormData.taskStatus" placeholder="任务状态" clearable>
            <el-option label="未开工" value="0"></el-option>
            <el-option label="已开工" value="1"></el-option>
            <el-option label="已完工" value="2"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>
    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">

      <div class="col-table-item fx-col" style="height: 70%;padding-bottom: 6px;" v-drag="'bottom'">
        <div class="table-header fx-b-c child-table">
          <div class="fx" style="align-items: baseline;">
            <!-- 零件图号下拉 -->
            <el-select v-model="FormData.momComponentDrawing" placeholder="零件图号" @change="selectComponentDrawing" filterable value-key="id">
              <el-option v-for="item in componentDrawingNoList" :key="item.id" :label="item.momComponentDrawingNo"
                :value="item">
                <div class="fx-b-c" v-if="item.taskStatus === 0">
                  <span>{{ item.momComponentDrawingNo }}</span>
                </div>
                <div class="fx-b-c" v-if="item.taskStatus === 1">
                  <span :style="{ color: '#409eff' }">{{ item.momComponentDrawingNo }}</span>
                  <el-icon color="#409eff"><WarningFilled /></el-icon>
                </div>
                <div class="fx-b-c" v-if="item.taskStatus === 2">
                  <span :style="{ color: '#1EC79D' }">{{ item.momComponentDrawingNo }}</span>
                  <el-icon color="#1EC79D"><SuccessFilled /></el-icon>
                </div>
              </el-option>
            </el-select>
            <el-button size="small" @click="prevDrawing" :disabled="!canGoPrev"
              style="margin-left: 8px;">上一页</el-button>
            <el-button size="small" @click="nextDrawing" :disabled="!canGoNext">下一页</el-button>
            <i class="spelling-tip">点击图片可查看大图</i>
          </div>
          <div class="fx fx-group">
            <div class="user-list">
              <el-tag v-for="user in userData">{{ user.name }}</el-tag>
            </div>
            <el-button type="primary" @click="addUser" size="small" style="color: #fff;"
              :color="__primary">配置协作人员</el-button>
          </div>
        </div>
        <!-- Spelling Area -->
        <el-row class="spelling-area">
          <el-col :span="16" class="fx-col image-area" @click="openPreview">
            <img v-if="currentImageId" :src="imageSrc" alt="拼屏示意图" class="spelling-image" />
            <span v-else class="no-image">暂无图片</span>
          </el-col>
          <el-col :span="8" class="spelling-area-right">
            <div v-for="(screens, groupId) in spellingData" :key="groupId" :title="screens.length + '个管屏'" class="spelling-group">
              <div v-for="(sequenceItems, sequence) in getSequenceGroupsForGroup(groupId)" :key="sequence"
                class="sequence-row" :class="{ 'fully-spliced': isSequenceGroupFullySpliced(groupId, sequence), 'row-splice-next': shouldRowSpliceWithNext(groupId, sequence) }">
                <el-checkbox-group v-model="selectedScreens[groupId]" class="fx ping-contain">
                  <el-checkbox v-for="(item,index) in sequenceItems" :key="item.id" :label="item" :style="{ 'z-index': 100 - index }"
                    :class="['have-margin', { 'not-margin': isItemSelected(groupId, item.id) }]">
                    <div class="fx ping-box">
                      <div class="ping-item fx fx-around" v-if="item.children"
                        :class="{ 'ping-bin': item.children }">
                        <div v-for="copy in item.children" class="fx-col ping-num-box">
                          <b class="ping-bold" >{{ copy.tubenum }}</b>
                          <b class="ping-len">{{ copy.tubelength }}</b>
                        </div>
                      </div>
                      <div v-else class="ping-item fx fx-col fx-around">
                        <b class="ping-bold">{{ item.tubenum }}</b>
                        <b class="ping-len">{{ item.tubelength }}</b>
                      </div>
                    </div>
                  </el-checkbox>
                </el-checkbox-group>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>

      <div class="fx-col fx-fill" style="height: 30%;">
        <!-- 子表 -->
        <el-row>
          <el-col :span="16" class="table-header fx-b-c">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>报工记录</h4>
            </div>
          </el-col>
          <el-col :span="8" class="table-header fx-b-c action-col">
            <span class="over-tip" v-if="overPlanDisabled">当前图号已完工，无法报工</span>
            <div class="fx fx-group action-buttons">
              <el-button type="primary" @click="reportData" size="small" :disabled="overPlanDisabled">报工</el-button>
              <el-button type="success" @click="overPlan" size="small" :disabled="overPlanDisabled">完工</el-button>
            </div>
          </el-col>
        </el-row>

        <el-row style="height: 88%;overflow-y: hidden;" v-loading="logTableLoading">
          <VTable :columns="(ColumnsB as any)" :table-data="bTableData">
            <template #action="{ row }">
              <el-button type="primary" size="small" @click="backPlan(row)">撤回</el-button>
            </template>
          </VTable>
        </el-row>
      </div>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <UserSelect @submit="checkUser" ref="ADDUSER" :cache="true"></UserSelect>
      <PartFilter ref="PARTFILTER" @select="handlePartSelect"></PartFilter>
      <FilePreview ref="PREVIEW"></FilePreview>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, computed } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post } from "@/utils/request";
import { Theme } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import UserSelect from "@/components/select/TeamUserSelect.vue";
import PartFilter from "./component/PartFilter.vue";
import FilePreview from "@/components/file/preview.vue";
import { ElMessageBox, ElNotification } from "element-plus";
import { WarningFilled, SuccessFilled } from '@element-plus/icons-vue';

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号",
  slot: "job_slot"
}, {
  prop: "momPartsDrawingNumber",
  label: "部件图号",
  slot: "part_slot"
}, {
  prop: "smallScreenForm",
  label: "拼屏形式"
}, {
  prop: "taskStatus",
  label: "任务状态",
  slot: "status_slot",
},]


// 表格字段配置
const ColumnsB = [
  {
    label: "拼法",
    prop: "spellings",
  },
  {
    label: "完整拼法",
    prop: "fullSpellings",
  },
  {
    label: "管屏编号",
    prop: "momComponentDrawingNo",
  },
  {
    label: "报工人",
    prop: "reportworker",
  }, {
    label: "班组",
    prop: "reportteam",
  }, {
    label: "报工时间",
    prop: "reporttime",
    width: 100,
  }, {
    label: "操作",
    prop: "-",
    slot: 'action',
    fixed: "right",
    width: 'auto'
  },
]

/* 2.变量声明 */

// 表单值
let FormData = reactive({
  id: "", // 主表id
  momJobNumber: "", // 工号
  momPartsDrawingNumber: "", // 部件号
  momComponentDrawing: {},// 零件信息
  momComponentDrawingNo: "", // 零件图号
  momComponentDrawingId: "", // 零件图号id
  smallScreenForm: '',// 拼屏形式
  taskStatus: "",// 状态
  workcenter: "", // 区域
})

// 完工报工按钮禁用
const overPlanDisabled = ref(false);

// 零件图号下拉
const componentDrawingNoList = ref<any[]>([]);

// 上一页/下一页相关
const currentIndex = computed(() => {
  return componentDrawingNoList.value.findIndex(item => item.id === FormData.momComponentDrawingId);
});
const canGoPrev = computed(() => currentIndex.value > 0);
const canGoNext = computed(() => currentIndex.value >= 0 && currentIndex.value < componentDrawingNoList.value.length - 1);

function prevDrawing() {
  const idx = currentIndex.value;
  if (idx > 0) {
    const item = componentDrawingNoList.value[idx - 1];
    FormData.momComponentDrawingId = item.id;
    FormData.momComponentDrawing = item;
    loadData();
  }
}

function nextDrawing() {
  const idx = currentIndex.value;
  if (idx >= 0 && idx < componentDrawingNoList.value.length - 1) {
    const item = componentDrawingNoList.value[idx + 1];
    FormData.momComponentDrawingId = item.id;
    FormData.momComponentDrawing = item;
    loadData();
  }
}

let logTableLoading = ref(false);//报工记录表格加载状态
let bTableData = ref([])//下子表格
// 人员列表
const ADDUSER = ref();
// 部件筛选弹窗
const PARTFILTER = ref();
// 人员列表
const userData = ref<any[]>([]);
// 图片预览
const PREVIEW = ref();

// 拼屏相关数据
const spellingData = ref<Record<string, any[]>>({}); // loadData返回的原始数据
const selectedScreens = ref<Record<string, any[]>>({}); // 每组选中的屏
const processedPingOpt = ref<Record<string, any[]>>({}); // 处理后的屏数据
const currentImageId = ref<string>(""); // 当前图片ID

// 序列分组数据，用于显示行边框和行间拼接
const sequenceGroups = ref<Record<string, Record<number, any[]>>>({});

// 仅用来显示的sequenceGroups
const displaySequenceGroups = ref<Record<string, Record<number, any[]>>>({});
// 获取某个 groupId 的 sequence 分组
function getSequenceGroupsForGroup(groupId: string): Record<number, any[]> {
  // 过滤掉不显示的数据
  return displaySequenceGroups.value[groupId] || {}
}

const imageSrc = computed(() => {
  return currentImageId.value ? `/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/${currentImageId.value}` : "";
});

function openPreview() {
  if (currentImageId.value) {
    PREVIEW.value?.init(currentImageId.value);
  }
}


function FilterPart() {
  PARTFILTER.value.open();
}

/* 3.事件函数 */


// 部件选择回调
async function handlePartSelect(data: any) {
  // 回显到 FormDataL
  FormData.momJobNumber = data.momjobnumber;
  FormData.momPartsDrawingNumber = data.mompartsdrawingnumber;
  FormData.id = data._fullRow.id;
  loadComponentDrawingNoList();

}
// 加载零件图号下拉
async function loadComponentDrawingNoList() {
  // 加载零件图号下拉
  componentDrawingNoList.value = [];
  // 清空零件图号
  FormData.momComponentDrawingId = "";
  const cmpRes = await $get("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpellingNew/getComponentDrawingNoList", { partOrderId: FormData.id })
  componentDrawingNoList.value = cmpRes.data || [];
  // 如果有数据就默认选中第一项，并执行加载明细数据
  if (componentDrawingNoList.value.length > 0) {
    FormData.momComponentDrawingId = componentDrawingNoList.value[0].id;
    FormData.momComponentDrawingNo = componentDrawingNoList.value[0].momComponentDrawingNo;
    FormData.momComponentDrawing = componentDrawingNoList.value[0];
    // 根据 taskStatus 判断完工状态，2为已完工
    overPlanDisabled.value = componentDrawingNoList.value[0].taskStatus === 2;
    loadData();
  }
}

// 选择零件
function selectComponentDrawing(item: any) {
  FormData.momComponentDrawingNo = item.momComponentDrawingNo;
  FormData.momComponentDrawingId = item.id;
  // 根据 taskStatus 判断完工状态，2为已完工
  overPlanDisabled.value = item.taskStatus === 2;

  loadData();
}

// 加载明细表数据
async function loadData() {
  if (!FormData.momPartsDrawingNumber && !FormData.momJobNumber) {
    ElNotification.warning("未选择工号或部件")
  } else if (!FormData.momComponentDrawingId) {
    ElNotification.warning("未选择零件图号")
  } else {
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpellingNew/getSpellingData", {
      ...FormData,
      // 零件图号，在componentDrawingNoList中找
      momComponentDrawingNo: componentDrawingNoList.value.find(item => item.id === FormData.momComponentDrawingId)?.momComponentDrawingNo,
      ids: FormData.momComponentDrawingId
    })
    if (res.data) {
      spellingData.value = res.data;
      processSpellingData();
      loadDataLog();
      // 从第一个数据项中提取图片ID
      const firstGroupKey = Object.keys(res.data)[0];
      if (firstGroupKey && res.data[firstGroupKey]?.length > 0) {
        const firstItem = res.data[firstGroupKey][0];
        const fileIds = firstItem.diagrams;
        currentImageId.value = fileIds ? fileIds.generalImageId : "";
      }
    }
  }
}

// 处理拼屏数据
function processSpellingData() {
  const result: Record<string, any[]> = {};
  const selected: Record<string, any[]> = {};
  const seqGroups: Record<string, Record<number, any[]>> = {};

  for (const groupId in spellingData.value) {
    seqGroups[groupId] = {};
    
    // 先按 sequence 分组
    const rowGroups: Record<number, any[]> = {};
    spellingData.value[groupId].forEach((item: any) => {
      const seq = item.sequence || 1;
      if (!rowGroups[seq]) {
        rowGroups[seq] = [];
      }
      rowGroups[seq].push({ ...item, show: true });
    });

    // 在每个行组内，按 compids 分组
    const processed: any[] = [];
    for (const seq in rowGroups) {
      const rowItems = rowGroups[Number(seq)];
      seqGroups[groupId][Number(seq)] = rowItems;

      // 行内按 compids 分组
      const compidObj: Record<string, any[]> = {};
      rowItems.forEach((item: any) => {
        if (item.compids) {
          if (!compidObj[item.compids]) {
            compidObj[item.compids] = [];
          }
          compidObj[item.compids].push(item);
        }
      });

      // 处理每个 compids 组
      for (const compids in compidObj) {
        const compidItems = compidObj[compids];
        if (compidItems.length > 1) {
          // 多个项需要拼接：第一个显示，后面隐藏
          compidItems[0].show = true;
          compidItems[0].children = JSON.parse(JSON.stringify(compidItems));
          compidItems.slice(1).forEach(item => {
            item.show = false;
          });
        }
        processed.push(compidItems[0]);
      }
    }

    result[groupId] = processed;
    selected[groupId] = [];
  }

  processedPingOpt.value = result;
  selectedScreens.value = selected;
  sequenceGroups.value = seqGroups;
  // 创建禁用来显示的数据
  displaySequenceGroups.value = {};
  Object.keys(seqGroups).forEach(key => {
    const obj = seqGroups[key];
    const newobj:any = {};
    for (const i in obj) {
      newobj[i] = obj[i].filter((item: any) => item.show);
    }
    displaySequenceGroups.value[key] = newobj;
  });
  
}

// 检查某个 sequence 组是否完全拼接（只有一个无需拼接的项，或者在sequenceGroups分组中，这个groupId下，sequence对应的项（拼接id:compids）全部相等）
function isSequenceGroupFullySpliced(groupId: string, sequence: number | string): boolean {
  // 使用 sequenceGroups 检查（包含所有原始数据），因为 processedPingOpt 可能不包含隐藏项
  const groupData = sequenceGroups.value[groupId] || {};
  if (Object.keys(groupData).length === 1) return false; // 如果组内只有一行，无法再拼接
  const seqItems = groupData[Number(sequence)] || [];

  console.log(groupId,sequence,groupData);
  
  // 如果本 sequence 仅有一项，说明无需拼接，认为已完成拼接
  if (seqItems.length === 1) return true;
  if (seqItems.length === 0) return false;

  // 多个项时，必须所有项都有 children 才算完全拼接
  // 检查所有项的 compids 是否相等
  const compids = seqItems[0].compids;
  return seqItems.every((item: any) => item.compids !== null && item.compids === compids);
}

// 判断当前行是否需要和下一行拼接（用于添加 row-splice-next 类名）
// 条件：当前行已完全拼接 且 当前行的最后一个可见项被选中
function shouldRowSpliceWithNext(groupId: string, sequence: number | string): boolean {
  const selected = selectedScreens.value[groupId] || [];
  if (selected.length === 0) return false;

  // 当前行必须完全拼接
  if (!isSequenceGroupFullySpliced(groupId, sequence)) return false;

  // 使用 sequenceGroups 获取当前行的所有项
  const groupData = sequenceGroups.value[groupId] || {};
  const currentSeqItems = (groupData[Number(sequence)] || []).filter((item: any) => item.show);
  if (currentSeqItems.length === 0) return false;

  // 当前行的最后一个可见项必须被选中
  const lastItem = currentSeqItems[currentSeqItems.length - 1];
  return selected.some((item: any) => item.id === lastItem.id);
}

// 判断项是否被选中
function isItemSelected(groupId: string, itemId: string): boolean {
  const selected = selectedScreens.value[groupId] || [];
  return selected.some((item: any) => item.id === itemId);
}


// 加载报工记录数据
async function loadDataLog() {
  logTableLoading.value = true;
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpellingNew/reportingRecords`, {
    id: FormData.id
  })
  logTableLoading.value = false;
  bTableData.value = res.data;
}
/* 4.功能按钮函数 */

// 完工
function overPlan() {
  ElMessageBox.confirm('完工后将无法报工，是否确认？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 遍历所有数据，传id去进行完工 (所有项的status都不为"2"的才执行请求)
    Promise.all(Object.values(spellingData.value).
      filter((arr:any[])=>arr.every(item=>item.status !== "2")).map((arr: any[]) => {
      const jid = arr[0].jid;
      return $get(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/Completion/${jid}`)
    })).then(() => {
      ElNotification.success("完工成功");
      loadData();
      loadDataLog();
    })

  }).catch(() => { })
}
// 撤回计划
function backPlan(row: any) {
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/Quash", row).then((res) => {
    ElNotification.success("撤回成功");
    Promise.all([
      loadData(),
      loadDataLog()
    ]);
  })
}

// 手动查询（先调用/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDataByDto查到工号部件号，取返回结果的第一条工号部件号以及id，然后调用/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDetailDataByDto查询管屏信息）
async function submitForm() {
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDataByDto`, {
    pageSize: 10,
    currentPage: 1,
    momJobNumber: FormData.momJobNumber,
    momPartsDrawingNumber: FormData.momPartsDrawingNumber,
  })
  // 如果查到条数大于1，则提示 请输入准确的工号和部件图号
  if (res.data.length > 1) {
    ElNotification.warning("请输入准确的工号和部件图号");
    return;
  } else if (res.data.length === 1) {
    FormData.id = res.data[0].id;
    FormData.momJobNumber = res.data[0].momjobnumber;
    FormData.momPartsDrawingNumber = res.data[0].mompartsdrawingnumber;
    loadComponentDrawingNoList();
  } else {
    overPlanDisabled.value = false;
    // 加载零件图号下拉
    componentDrawingNoList.value = [];
    // 清空零件图号
    FormData.momComponentDrawingId = "";
    // 清空数据
    spellingData.value = {};
    processedPingOpt.value = {};
    sequenceGroups.value = {};
    currentImageId.value = ""; // 清空图片ID
  }
}

// 报工
function reportData() {
  if (userData.value.length === 0) {
    ElNotification.warning("请先配置协助人员!");
    addUser();
    return;
  }
  const userIds = userData.value.map((item: any) => item.id);
  console.log("选中：", selectedScreens.value);
  // 遍历选中项次，如果某个选中项次中包含了两条及两条以上的数据，则对这项进行报工。此处要使用Promise.all
  const report = Object.keys(selectedScreens.value).map((groupId: string) => {
    return {
      id: groupId,
      smallScreenTypes: selectedScreens.value[groupId].sort((a: any, b: any) => a.index - b.index),
    }
  })
  const reportId: any[] = [];
  report.forEach(item => {
    if (item.smallScreenTypes.length >= 2) {
      reportId.push(item.smallScreenTypes);
    }
  })
  if (reportId.length > 0) {
    Promise.all(reportId.map(item => {
      return $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/saveData", {
        smallScreenTypes: item,
        userIds: userIds,
        detail: {
          momjobnumber: FormData.momJobNumber,
          mompartsdrawingnumber: FormData.momPartsDrawingNumber,
          momcomponentdrawingno: FormData.momComponentDrawingNo,
          momcomponentdrawingid: FormData.momComponentDrawingId,
          id: FormData.id,
        },
      })
    })).then(() => {
      ElNotification.success("报工成功");
      loadData();
      loadDataLog();
    })
  } else {
    ElNotification.warning("请选择至少两项进行报工");
    return;
  }
}

// 选择人员
function checkUser(data: any[]) {
  userData.value = data;
}
// 添加人员
function addUser() {
  ADDUSER.value.open();
}
/* 5.默认执行函数 */

</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.child-table {
  border-top: 1px var(--el-border-color) var(--el-border-style);
  padding-top: 10px;
  padding-bottom: 10px;
}

.action-col {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  padding-right: 10px;
}

.action-buttons {
  width: 100%;
  max-width: 200px;

  .el-button {
    flex: 1;
  }
}

.spelling-area {
  height: 90%;
  overflow-y: hidden;
  border-top: 1px solid var(--el-border-color);
}

.user-list {
  display: flex;
  flex-wrap: wrap;
  margin-right: 10px;
  gap: 5px;

  .el-tag {
    margin-bottom: 5px;
  }
}

.show-more-icon {
  cursor: pointer;
  font-size: 16px;
  color: #999;
  transition: all 0.3s ease;

  &:hover {
    color: #666;
  }
}

.plantimes {
  width: 280px;
}

.image-area {
  height: 100%;
  overflow: auto;
  background-color: #f5f5f5;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  border-right: 1px solid #dcdfe6;

  .spelling-image {
    width: 100%;
    height: auto;
  }

  .no-image {
    color: #999;
    font-size: 14px;
  }
}

.spelling-area-right {
  height: 100%;
  overflow-y: auto;
  padding: 10px;
}

.spelling-group {
  margin-bottom: 15px;
  padding: 10px;
  background-color: #fff;
  border-radius: 5px;
  border: 1px solid #f77f2c;
}

.sequence-row {
  padding: 8px;
  margin-bottom: 8px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background-color: #fafafa;
  position: relative;
  transition: all 0.3s ease;

  &:last-child {
    margin-bottom: 0;
  }

  /* 已经完成本行拼接的项 */
  &.fully-spliced {
    border: 2px dashed #67c23a;
    background-color: #f0f9eb;

    &::before {
      content: "可拼接";
      position: absolute;
      top: -10px;
      right: 10px;
      background-color: #67c23a;
      color: #fff;
      font-size: 10px;
      padding: 1px 6px;
      border-radius: 3px;
      white-space: nowrap;
    }

    .have-margin {
      width: 100%;
    }
  }

  /* 需要和下一行拼接的选中项 */
  &.row-splice-next {
    border: 2px solid #409eff;
    background-color: #ecf5ff;
    box-shadow: 0 0 8px rgba(64, 158, 255, 0.3);

    &::before {
      content: "已选择拼接";
      position: absolute;
      top: -10px;
      right: 10px;
      background-color: #409eff;
      color: #fff;
      font-size: 10px;
      padding: 1px 6px;
      border-radius: 3px;
      white-space: nowrap;
    }
  }
}

.ping-contain {
  flex-wrap: wrap;

  .ping-item {
    height: 36px;
    width: fit-content;
    border: 1px solid #dddddd;
    border-radius: 5px;
    padding: 0 5px;

    .ping-bold {
      color: #FF6666;
      font-size: 20px;
    }

    .ping-num-box {
      position: relative;
      margin-right: 10px;
    }

    .ping-num-box+.ping-num-box::before {
      content: "+";
      color: #484848;
      position: absolute;
      left: -10px;
      top: 3px;
    }

    .ping-len {
      color: #333;
      font-size: 12px;
      font-weight: 400;
    }
  }

  .ping-bin {
    background-color: #e3e3e3;
  }

  .have-margin {
    margin-right: 0;
    margin-left: 7px;
  }

  .is-checked {
    .ping-box .ping-item {
      border-color: #409eff;
      color: #333;
      background-color: #99CCFFAF;
    }
  }

  .not-margin+.not-margin {
    margin-left: -10px !important;
    position: relative;

    &::after {
      content: "~";
      position: absolute;
      left: 6.5px;
      top: 4px;
      color: #3f85e2;
    }

    &::before {
      content: "~";
      position: absolute;
      left: 6.5px;
      bottom: 4px;
      color: #3f85e2;
    }
  }


}
/* 行间拼接样式 - 两行之间用虚线连接 */
.row-splice-next + .row-splice-next {
  position: relative;

  &::before {
    content: "";
    position: absolute;
    left: 20px;
    right: 20px;
    top: -12px;
    height: 2px;
    background: repeating-linear-gradient(
      90deg,
      #409eff 0,
      #409eff 6px,
      transparent 6px,
      transparent 12px
    );
  }

  &::after {
    content: "已拼接";
    position: absolute;
    left: 51%;
    top: -15px;
    transform: translateX(-50%);
    background-color: #409eff;
    color: #fff;
    font-size: 10px;
    padding: 1px 8px;
    border-radius: 3px;
    white-space: nowrap;
  }
}

.el-checkbox {
  height: auto;
  transition: 0.6s ease-out;
}

.main-btm {
  border-left: 1px solid var(--el-border-color);
  border-bottom: 1px solid var(--el-border-color);
  padding: 0 0 5px 20px;
}

.over-tip {
  margin-right: 10px;
  color: red;
}
.spelling-tip {
  color: #999;
  margin-left: 20px;
  font-size: 12px;
}
</style>
