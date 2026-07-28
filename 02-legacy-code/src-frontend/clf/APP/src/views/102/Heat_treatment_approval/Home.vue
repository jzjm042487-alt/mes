<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div style="width: 100%; margin: auto; position: relative">
          <el-tabs
            v-model="activeName"
            class="demo-tabs"
            @tab-click="handleClick"
          >
            <el-tab-pane label="待完成" name="first"></el-tab-pane>
            <el-tab-pane label="已完成" name="second"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row
            :gutter="5"
            align="middle"
            justify="space-around"
            class="aside-search"
          >
            <el-col>
              <div style="display: flex; flex-wrap: wrap; padding-bottom: 10px">
                <div class="headerview" style="width: 49%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 100%"
                    v-model="search.jobNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="工号"
                  >
                  </el-input>
                </div>
                <div class="headerview" style="width: 49%; margin-left: 1%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 100%"
                    v-model="search.partDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                  </el-input>
                </div>
                <div class="headerview" style="width: 50%; margin: auto">
                  <el-select
                    style="width: 98%"
                    ref="selectblur"
                    @visible-change="momallocationidVisible"
                    v-model="search.qcFormTemplateId"
                    @change="loadData(1)"
                    placeholder="表单名称"
                  >
                    <el-option
                      v-for="item in qcFormTemplateNamelist"
                      :key="item.id"
                      :label="item.name"
                      :value="item.id"
                    ></el-option>
                  </el-select>
                </div>
                <div class="headerview" style="width: 50%">
                  <el-input
                    size="default"
                    v-model="search.htFurnaceNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="热处理炉次"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template>
                  </el-input>
                </div>
              </div>
            </el-col>
            <div style="width: 100%">
              <el-pagination
                :total="pagination.total" :pager-count="5"
                :current-page="pagination.pageNumber"
                :page-size="pagination.pageSize"
                @current-change="loadDataclick"
                layout="total, prev, pager, next ,slot"
                background
                size="small"
                style="margin: 0 0 0 auto"
              ></el-pagination>
            </div>
          </el-row>
          <ListCard
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
          </ListCard>
        </div>
      </div>
    </main>
    <!-- 报表展示 -->
    <el-drawer
      v-model="reportpopup"
      direction="btt"
      size="70vh"
      :close-on-click-modal="true"
      :with-header="false"
    >
      <iframe
        :src="reporturl"
        style="width: 100%; height: 100%"
        frameborder="0"
      ></iframe>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
import type { TabsPaneContext } from "element-plus";
onMounted(() => {
  document.title = "102热处理审批";
  // 获取其他页面传过来的筛选条件
  let queryParams = {};
  queryParams = route.query;
  const params = queryParams as any; 
  if (route.query.momqctask) {
    search.value.id = route.query.momqctask;
    isreturn.value = params.isreturn || false; //是否返回
    waterpressure.value = params.waterpressure || false; //水压报工跳转过来的
    sessionStorage.setItem("luciflag", params.luciflag);
    loadData(1);
    get_qcFormTemplateName();
    return;
  } else if (params.gh) {
    search.value.jobNumber = params.gh; //工号
    search.value.qcFormTemplateId = params.formid; //表单名称ID
    search.value.partDrawingNumber = params.bjth; //部件图号
    search.value.dispatchOrderId_componentDrawingNumber = params.gpth; //零件图号
    isreturn.value = params.isreturn || false; //是否返回
    search.value.assemblyBatchNo = params.mombatchno
      ? decodeURIComponent(params.mombatchno)
      : "";
    waterpressure.value = params.waterpressure || false; //水压报工跳转过来的
    checkedassemblyBatchNoList.value = params.checkedassemblyBatchNoList
      ? JSON.parse(params.checkedassemblyBatchNoList)
      : [];
  }
  // 获取缓存的筛选条件
  let [searchdaata] = [sessionStorage.getItem("searchdaata")];
  if (searchdaata) {
    Object.assign(search.value, JSON.parse(searchdaata));
    activeName.value = search.value.taskStatus == 3 ? "first" : "second";
  }
  get_qcFormTemplateName();
  sessionStorage.removeItem("searchdaata");
});
const router = useRouter();
const route = useRoute();
let reportpopup = ref(false); //报表弹窗
let reporturl = ref(""); //报表地址
let loading = ref(false);
let isreturn = ref(false); //是否跳转回去
let waterpressure = ref(false); //水压报工
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
const selectblur = ref();
// 查询
let search = ref<any>({
  id: "",
  nonNullPackageNo: false,
  htFurnaceNumber: "",
  assemblyBatchNo: "", //批次号
  jobNumber: "", //工号
  partDrawingNumber: "", //部件图号
  dispatchOrderId_componentDrawingNumber: "", //零件图号
  taskStatus: "3", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
  qcTaskType: "",
  qcFormTemplateId: "", // 表单名称ID
});
function momallocationidVisible(data: any) {
  if (!data) {
    selectblur.value.blur();
  }
}
let activeName = ref("first"); //first
const handleClick = (tab: TabsPaneContext, event: Event) => {
  pagination.pageNumber = 1;
  search.value.taskStatus = tab.index == "0" ? 3 : 4;
  window.sessionStorage.setItem("taskStatus", tab.index + "");
  loadData(1);
};
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let data: any = {
    ...search.value,
    pagination: {
      pageIndex: pagination.pageNumber,
      pageSize: pagination.pageSize,
    },
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/ht/queryQcWeldTask",
    data
  );
  if (res.qcTaskHts.length > 0) {
    listData.value = res.qcTaskHts;
    pagination.total = res.pagination.totalCount;
  } else {
    pagination.total = 0;
    listData.value = [];
    // WHW  51S216MX 39# 正面
    //  这四个值都有的时候 接口没有返回值就跳转   batchno批次号 jobnumber工号 drawing 部件图号 formid 表单名称ID
    let item = search.value;
    if (
      item.jobNumber &&
      item.partDrawingNumber &&
      item.assemblyBatchNo &&
      item.qcFormTemplateId
    ) {
      reportpopup.value = true;
      let datas =
        "&jobnumber=" +
        item.jobNumber +
        "&drawing=" +
        item.partDrawingNumber +
        "&batchno=" +
        encodeURIComponent(item.assemblyBatchNo) +
        "&formid=" +
        item.qcFormTemplateId;
      reporturl.value =
        "http://10.81.132.31:8080/webroot/decision/view/report?viewlet=102%252F%25E6%25B0%25B4%25E5%258E%258B%25E8%25A1%25A8%25E5%258D%2595%25E6%259F%25A5%25E8%25AF%25A2.cpt&ref_t=design&ref_c=aa6acffc-db99-4bc6-9571-a700044a8394" +
        datas;
    }
  }
}
// 查询表单名称数据
async function get_qcFormTemplateName() {
  let data: any = {
    datalist: [],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
    axiosdata2(data)
  );
  if (res.returnValue.result.length > 0) {
    let arrlist:any = [];
    res.returnValue.result.forEach((item, index) => {
      // if(item.name=='102管屏水压自检'||item.name=='102热处理装炉自检'){
      //   arrlist.push(item)
      // }
      if (
        item.id == "5c1c5f1b-1ae9-4a1f-86ad-9083bc1f0f3e" ||
        item.id == "97b9e137-0375-4c04-b233-b56ce3eaf105"
      ) {
        arrlist.push(item);
      }
    });
    qcFormTemplateNamelist.value = arrlist;
    if (arrlist.length > 0) {
      search.value.qcFormTemplateId =
        search.value.qcFormTemplateId || arrlist[0].id;
    } else {
      search.value.qcFormTemplateId = search.value.qcFormTemplateId;
    }
    loadData(1);
  } else {
    qcFormTemplateNamelist.value = [];
  }
}

function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}


interface listType {
  [x: string]: any;
}
let checkedassemblyBatchNoList = ref<listType[]>([]); //传过来的批量报工数据
let listData = ref<listType[]>([]);
let qcFormTemplateNamelist = ref<listType[]>([]); // 表单名称下拉选择数据
// 卡片字段
let fieldConf = [
  {
    label: "工作号:",
    prop: "jobNumber",
  },
  {
    label: "批次号:",
    prop: "assemblyBatchNo",
  },
  {
    label: "部件图号:",
    prop: "partDrawingNumber",
  },
  {
    label: "零件图号:",
    prop: "componentDrawingNumber",
  },
  {
    label: "质检点位:",
    prop: "qcPointTypeName",
  },
  {
    label: "热处理炉次:",
    prop: "htFurnaceNumber",
  },
  {
    label: "热处理典卡:",
    span: "2",
    prop: "htPointCard",
  },
  {
    label: "工序名称:",
    span: "2",
    prop: "processName",
  },
  {
    label: "表单名称:",
    span: "2",
    prop: "qcFormTemplateName",
  },
];
// 参数封装方法 焊缝明细参数
function axiosdata2(e: any) {
  let FilterConditions: Array<{}> = [];
  if (e) {
    e.datalist.forEach((item: any) => {
      if (item.Lbracket) {
        FilterConditions.push({
          FilterField: item.name, //字段名
          Compare: item.Compare, //默认0  需要模糊查询就传6
          Value: item.value, //参数值
          Relation: item.Relation || 1,
          Lbracket: item.Lbracket,
          Expresstype: 0,
        });
      } else if (item.Rbracket) {
        FilterConditions.push({
          FilterField: item.name, //字段名
          Compare: item.Compare, //默认0  需要模糊查询就传6
          Value: item.value, //参数值
          Relation: item.Relation || 1,
          Rbracket: item.Rbracket,
          Expresstype: 0,
        });
      } else {
        FilterConditions.push({
          FilterField: item.name, //字段名
          Compare: item.Compare, //默认0  需要模糊查询就传6
          Value: item.value, //参数值
          Relation: item.Relation || 1,
          Expresstype: 0,
        });
      }
    });
  }
  // relation":0   //如果是最后一个就加上这个
  if (FilterConditions.length > 0) {
    FilterConditions.forEach((item: any, index) => {
      if (FilterConditions.length - 1 == index) {
        item.relation = 0;
      }
    });
  }
  let datas = {
    entityFilter: {
      FilterConditions: FilterConditions,
      SortConditions: [],
      IsUsePagination: e ? e.IsUsePagination : false, //是否需要分页
      Pagination: {
        PageIndex: e ? e.pageNumber : 0,
        PageSize: e ? e.pageSize : 0,
        PageCount: 0,
        TotalCount: 0,
      },
    },
  };
  return datas;
}

// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem("searchdaata", JSON.stringify(search.value));
  obj.isreturn = isreturn.value; // 油包跳转过来的 是否跳转回去
  obj.waterpressure = waterpressure.value; //水压跳转过来的 是否跳转回去
  obj.checkedassemblyBatchNoList = checkedassemblyBatchNoList.value;
  router.push({
    name: "Heat_treatment_detail",
    state: { params: JSON.stringify(obj) },
  });
}
</script>

<style scoped>
.Testingtype {
  position: absolute;
  right: 0;
  top: 10px;
  z-index: 3;
}

.headerview {
  width: 50%;
  display: flex;
  align-items: center;
  padding-top: 8px;
}

.pd-btm {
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
  content: "";
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
