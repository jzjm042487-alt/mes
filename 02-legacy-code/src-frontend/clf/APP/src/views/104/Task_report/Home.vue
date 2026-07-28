<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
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
                <div class="headerview">
                  <el-select
                    style="width: 98%"
                    v-model="search.jobnumber"
                    filterable
                    ref="selectblur1" @visible-change="momallocationidVisible"
                    @change="JobnumberList_change"
                    clearable
                    placeholder="工号"
                  >
                    <el-option
                      v-for="(item, index) in JobnumberList"
                      :key="index"
                      :label="item.momjobnumber"
                      :value="item.momjobnumber"
                    ></el-option>
                  </el-select>
                  <!-- <el-input size="default" clearable style="width: 98%;" v-model="search.jobnumber"
                                        @keyup.enter="loadData(1)" placeholder="工号">
                                    </el-input> -->
                </div>
                <div class="headerview">
                  <el-select
                    style="width: 100%"
                    v-model="search.partsdrawingnumber"
                    @change="partsdrawingnumber_change"
                    filterable
                    clearable
                    ref="selectblur2" @visible-change="momallocationidVisible"
                    placeholder="部件图号"
                  >
                    <el-option
                      v-for="(item, index) in queryDrawingnumberByJobnumberList"
                      :key="index"
                      :label="item.mompartsdrawingnumber"
                      :value="item.mompartsdrawingnumber"
                    ></el-option>
                  </el-select>
                  <!-- <el-input size="default" clearable style="width: 98%;"
                                        v-model="search.partsdrawingnumber" @keyup.enter="loadData(1)"
                                        placeholder="部件图号">
                                    </el-input> -->
                </div>
               
                <!-- <div class="headerview">
                                    <el-input size="default" clearable style="width: 98%;" v-model="search.batchno"
                                        @keyup.enter="loadData(1)" placeholder="批次号">
                                    </el-input>
                                </div> -->
                <div class="headerview">
                  <el-select
                   style="width: 98%"
                    @change="loadData(1)"
                    v-model="search.componentdrawingnumber"
                    clearable
                    placeholder="零件图号"
                  >
                    <el-option
                      v-for="(item, index) in queryComponentList"
                      :key="index"
                      :label="item.componentdrawingnumber"
                      :value="item.componentdrawingnumber"
                    ></el-option>
                  </el-select>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    style="width: 100%"
                    v-model="search.processserialnumber"
                    @keyup.enter="loadData(1)"
                    placeholder="工序序号"
                  >
                  </el-input>
                </div>
                 <div class="headerview" style="width: 100%">
                  <el-select
                    style="width: 100%"
                    ref="selectblur"
                    @visible-change="momallocationidVisible"
                    multiple
                    v-model="search.productionstatus"
                    filterable
                    @change="loadData(1)"
                    clearable
                    placeholder="任务状态"
                  >
                    <el-option label="未开工" value="0"></el-option>
                    <el-option label="执行中" value="1"></el-option>
                    <el-option label="已完工" value="2"></el-option>
                    <el-option label="已报检" value="3"></el-option>
                    <el-option label="关闭" value="4"></el-option>
                    <el-option label="已暂停" value="11"></el-option>
                    <el-option label="结束" value="12"></el-option>
                  </el-select>
                </div>
                <div class="headerview"  style="width: 100%">
                  <el-input
                    size="default"
                    v-model="search.processcontent"
                    @keyup.enter="loadData(1)"
                    placeholder="工序内容"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template>
                  </el-input>
                </div>
              </div>
            </el-col>
            <el-pagination
              :total="pagination.total"
              :pagerCount="5"
              :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize"
              @current-change="loadDataclick"
              layout="total, prev, pager, next ,slot"
              background
              size="small"
              style="margin: 0 0 0 auto"
            ></el-pagination>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
            <template #default="{ row }">
              <button
                class="btn bgcolor"
                v-if="row.productionstatus == 0"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 1)"
              >
                调序申请
              </button>
              <button
                class="btn bgcolor" 
                v-if="row.canStartStatus == 1"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 2)"
              >
                报工
              </button>
              <button
                class="btn bgcolor"
                v-if="row.productionstatus != 0"
                style="margin-bottom: 10px; margin-right: 10px"
                @click.stop="item_change(row, 3)"
              >
                报工记录
              </button>
              <button
                class="btn bgcolor"
                style="margin-bottom: 10px;margin-right: 10px "
                @click.stop="item_change(row, 4)"
              >
                物料齐套
              </button>
               <button
               v-if="row.productionstatus==0||row.productionstatus==1||row.productionstatus==2"
                class="btn bgcolor"
                style="margin-bottom: 10px"
                @click.stop="item_change(row, 5)"
              >
                表单填写
              </button>
            </template>
          </ListCard>
        </div>
      </div>
    </main>
    <!-- 调序申请 -->
    <el-drawer
      v-model="drawer"
      title="调序申请"
      :close-on-click-modal="false"
      :with-header="false"
      direction="btt"
      size="65%"
    >
      <template #default>
        <div style="height: 90%; overflow: auto">
          <div
            class="center_views"
            v-for="(item, index) in Sequence_adjustmentList"
            :key="index"
          >
            <div style="width: 100%">
              调序原因：<el-input
                size="default"
                clearable
                style="width: 70%"
                v-model="item.adjustReason"
                placeholder="调序原因"
              >
              </el-input>
            </div>
            <div>工号：{{ item.jobnumber }}</div>
            <div>部件图号：{{ item.partsdrawingnumber }}</div>
            <div style="width: 100%">项目名称：{{ item.projectname }}</div>
            <div style="width: 100%">部件名称：{{ item.partsdrawingname }}</div>
            <div>零件图号：{{ item.componentdrawingnumber }}</div>
            <div style="width: 100%">
              零件名称：{{ item.componentdrawingname }}
            </div>
            <div style="width: 100%">
              调序工序：
              <el-select
                style="width: 70%"
                v-model="item.adjustSerialNumber"
                clearable
                placeholder="调序工序"
              >
                <el-option
                  v-for="(item, index) in queryAdjustOrderList"
                  :key="item.processserialnumber"
                  :label="item.processinfo"
                  :value="item.processserialnumber"
                ></el-option>
              </el-select>
            </div>
            <div style="width: 100%">工序信息：{{ item.processinfo }}</div>
          </div>
        </div>
        <div>
          <el-button
            type=""
            @click="drawer = false"
            size="large"
            style="width: 35%"
            >取消</el-button
          >
          <el-button
            type="primary"
            @click="tiaoxusaveclick"
            size="large"
            style="width: 35%"
            >确定</el-button
          >
        </div>
      </template>
    </el-drawer>
    <!-- 物料齐套 -->
    <el-drawer
      v-model="Kitting"
      title="物料齐套"
      :close-on-click-modal="true"
      :with-header="false"
      direction="btt"
      size="65%"
    >
      <template #default>
        <div style="height: 90%; overflow: auto">
          <div
            v-if="KittingList.length > 0"
            class="center_views"
            v-for="(item, index) in KittingList"
            :key="index"
          >
            <div>工号：{{ item.jobnumber }}</div>
            <div>部件图号：{{ item.partsdrawingnumber }}</div>
            <div>需求量：{{ item.consumedquantity }}</div>
            <div>库存量：{{ item.currentinventory }}</div>
            <div>是否齐套：{{ item.iskitting == 0 ? "否" : "是" }}</div>
          </div>
          <div
            v-else
            style="padding: 100px 0; text-align: center; font-size: 14px"
          >
            暂无数据
          </div>
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
import { ElMessage, ElMessageBox } from "element-plus";
onMounted(() => {
  document.title = "任务报工";

  // 获取缓存的筛选条件
  let searchvalue= JSON.parse(sessionStorage.getItem("searchdata")||"{}");
  Object.assign(search.value, searchvalue)
  let [jobnumber,partsdrawingnumber,componentdrawingnumber,] = [searchvalue.jobnumber,searchvalue.partsdrawingnumber,searchvalue.componentdrawingnumber];
  loadData(1);
  queryUserTeamInfo(); //获取当前用户数据
  //获取工号下拉
  get_queryJobnumberList();
  if (jobnumber) {
    JobnumberList_change(jobnumber);
    search.value.partsdrawingnumber = partsdrawingnumber || "";
    setTimeout(() => {
      partsdrawingnumber_change(partsdrawingnumber);
      search.value.componentdrawingnumber = componentdrawingnumber || "";
    }, 500);
  }
  sessionStorage.removeItem("searchdata");
});
// 部件图号选择事件
function partsdrawingnumber_change(e: any) {
  if (e) {
    let id = "";
    queryDrawingnumberByJobnumberList.value.forEach((item: any) => {
      if (item.mompartsdrawingnumber == e) {
        id = item.id;
      }
    });
    get_queryComponentList(id);
  } else {
    search.value.componentdrawingnumber = "";
    queryComponentList.value = [];
  }
}
// 工号选择事件
function JobnumberList_change(e: any) {
  search.value.partsdrawingnumber = "";
  search.value.componentdrawingnumber = "";
  queryDrawingnumberByJobnumberList.value = [];
  queryComponentList.value = [];
  if (e) {
    get_queryDrawingnumberByJobnumber(e);
  } else {
    loadData(1);
  }
}
// 获取当前班组 用户数据
async function queryUserTeamInfo() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo",
    {},false
  );
  if (res.status == 200) {
    if (res.team) {
      is_welder.value = res.team.momteamname.includes("焊");
    }
  } else {
    ElMessage.error(res.info);
  }
}
// 根据id获取零件图号下拉数据
async function get_queryComponentList(id: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryComponentList",
    {
      id: id,
    },
    false
  );
  if (res.status == 200) {
    queryComponentList.value = res.data || [];
  } else {
    queryComponentList.value = [];
    ElMessage.error(res.info);
  }
}
// 获取部件图号下拉数据
async function get_queryDrawingnumberByJobnumber(momjobnumber: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryDrawingnumberByJobnumber",
    {
      momjobnumber: momjobnumber,
    },
    false
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      const uniqueArr = res.data.filter(
        (item, index) =>
          res.data.findIndex(
            (obj) => obj.mompartsdrawingnumber === item.mompartsdrawingnumber
          ) === index
      );
      queryDrawingnumberByJobnumberList.value = uniqueArr;
    } else {
      queryDrawingnumberByJobnumberList.value = [];
    }
  } else {
    queryDrawingnumberByJobnumberList.value = [];
    ElMessage.error(res.info);
  }
}
// 获取工号下拉数据
async function get_queryJobnumberList() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryJobnumberList",
    {
      momjobnumber: "",
      startpage: 1,
      limitlength: 300,
    },false
  );
  if (res.status == 200) {
    JobnumberList.value = res.data || [];
  } else {
    JobnumberList.value = [];
    ElMessage.error(res.info);
  }
}

// 解决手机端下拉框搜索闪退的问题
function momallocationidVisible(data: any) {
  if (!data) {
    selectblur.value.blur();
    selectblur1.value.blur();
    selectblur2.value.blur();
  }
}
// 获取调序申请下拉数据
async function get_queryAdjustOrderList(row: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryAdjustOrderList",
    {
      batchComponentorderId: row.batchComponentorderId, //零件分批ID
      processserialnumber: row.processserialnumber, //工序序号
    }
  );
  if (res.status == 200) {
    queryAdjustOrderList.value = res.data || [];
  } else {
    queryAdjustOrderList.value = [];
    ElMessage.error(res.info);
  }
}
// 获取物料齐套数据
async function get_KittingList(id: any) {
  let res = await $post(
    "api/dgmompt/dgmomgl/v1.0/Material/queryMaterialKittingInfo",
    { id: id }
  );
  if (res.status == 200) {
    KittingList.value = res.data;
  } else {
    ElMessage.error(res.info);
  }
}
// 调序申请确定按钮
async function tiaoxusaveclick(params: any) {
  for (let index = 0; index < Sequence_adjustmentList.value.length; index++) {
    if (Sequence_adjustmentList.value[index].adjustReason == "") {
      ElMessage.error("请输入调序原因!");
      return;
    }
    if (Sequence_adjustmentList.value[index].adjustSerialNumber == "") {
      ElMessage.error("请选择调序工序!");
      return;
    }
  }
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/submitForApproval",
    Sequence_adjustmentList.value[0]
  );
  if (res.status == 200) {
    ElMessage.success("调序申请成功！");
    drawer.value = false;
    loadData(1);
  } else {
    ElMessage.error(res.info);
  }
}
// 1调序申请 2报工  3报工记录  4物料齐套 5表单填写 点击事件
function item_change(row: any, num: any) {
  if (num == 1) {
    Sequence_adjustmentList.value = [];
    Sequence_adjustmentList.value = [
      {
        batchComponentorderId: row.batchComponentorderId, //零件订单批次id
        dispatchingOrderId: row.id, // 派工单id
        partorderplanid: row.partorderplanid, //部件计划id
        partsdrawingnumber: row.partsdrawingnumber, //部件图号
        partsdrawingname: row.partsdrawingname, //部件名称
        jobnumber: row.jobnumber, //工号
        componentdrawingnumber: row.componentdrawingnumber, //零件图号
        componentdrawingname: row.componentdrawingname, //零件名称
        processserialnumber: row.processserialnumber, //工序序号
        processname: row.processname, //工序名称
        adjustReason: "生产调序", //调序原因
        adjustSerialNumber: "", //调序工序序号
        projectname: row.projectname,
        processinfo: row.processinfo,
      },
    ];
    drawer.value = true;
    get_queryAdjustOrderList(row);
  } else if (num == 2) {
    if(is_welder.value&&!row.executiveteam){
      ElMessage.error('该任务需要班组长进行派工！');return
    }
    goTask();
    router.push({
      name: "Report_work_execution",
      state: { params: JSON.stringify(row) },
    });
  } else if (num == 3) {
    window.sessionStorage.setItem("searchdata",JSON.stringify(search.value));
    router.push({
      name: "Workreportrecord",
      state: { params: JSON.stringify(row) },
    });
  } else if(num==4){
    Kitting.value = true;
    setTimeout(() => {
      get_KittingList(row.id);
    }, 100);
  }else{
     goTask();
     router.push({
      name: "Expressionfilling",
      state: { params: JSON.stringify(row) },
    });
  }
}
const removeHtmlTag = (str, tag = 'p') => {
  if (!str) return str; // 空值直接返回
  const reg = new RegExp(`<\/?${tag}\\s*>`, 'gi'); // 动态生成正则
  return str.replace(reg, '');
};
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let datas: any = {
    processserialnumber: search.value.processserialnumber, //工序序号
    processcontent: search.value.processcontent, //工序内容
    searchType: 1,
    componentdrawingnumber: search.value.componentdrawingnumber,
    productionstatus: search.value.productionstatus
      ? search.value.productionstatus.join(",")
      : "", //任务状态
    jobnumber: search.value.jobnumber, //工号
    partsdrawingnumber: search.value.partsdrawingnumber, //部件图号
    batchno: search.value.batchno, //批次号
    processname: search.value.processname, //工序名称
    currentPage: pagination.pageNumber,
    pageSize: pagination.pageSize,
  };
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderListByConditions",datas);
  if (res.status == 200) {
    if(res.data&&res.data.length>0){
         res.data.forEach((item) => {
           item.processserialnumberList=item.processserialnumber.split('-')
                  if(item.processserialnumberList[0]<2){
                    item.canStartStatus='1'
                  } 
                   item.momzcwjandhc=item.momzcwjandhc?removeHtmlTag(item.momzcwjandhc):'' //处理wps号 去除p标签
         });
     }
    listData.value = res.data || [];
    pagination.total = res.count;
  } else {
    listData.value = [];
    ElMessage.error(res.info);
  }
}

function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}


let is_welder=ref(false);  //是否是焊工
let JobnumberList = ref<listType[]>([]); //工号下拉数据
let queryDrawingnumberByJobnumberList = ref<listType[]>([]); //部件图号下拉数据
let queryComponentList = ref<listType[]>([]); //零件图号下拉数据
const router = useRouter();
const route = useRoute();
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
const selectblur = ref();
const selectblur1 = ref();
const selectblur2 = ref();
// 查询
let search = ref<any>({
  processserialnumber: "", //工序序号
  processcontent: "", //工序内容
  productionstatus: ["0", "1"], //任务状态
  jobnumber: "", //工号
  componentdrawingname: "", //零件名称
  partsdrawingnumber: "", //部件图号
  batchno: "", //批次号
  processname: "", //工序名称
});
let drawer = ref(false); // 侧边弹窗
let Kitting = ref(false); // 物料齐套弹窗
interface listType {
  [x: string]: any;
}
// 调序申请下拉数据
let queryAdjustOrderList = ref<listType[]>([]);
// 调蓄申请列表
let Sequence_adjustmentList = ref<listType[]>([]);

// 主列表数据
let listData = ref<listType[]>([]);
// 物料齐套数据
let KittingList = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "任务状态:",
    prop: "productionstatus",
    format: (val: string) => {
      if (val == "0") {
        return "未开工";
      } else if (val == "1") {
        return "执行中";
      } else if (val == "2") {
        return "已完工";
      } else if (val == "3") {
        return "已报检";
      } else if (val == "4") {
        return "关闭";
      } else if (val == "11") {
        return "已暂停";
      } else if (val == "12") {
        return "结束";
      }
    },
  },
  {
    label: "开工状态:",
    prop: "canStartStatus",
    format: (val: any, row: any) => {
      if (row.productionstatus == 2) {
        return "已完工";
      }
       if (row.productionstatus < 2) {
        if(row.canStartStatus==0){
           return "不可开工";
        }
        if(row.canStartStatus==1){
           return "可开工";
        }
      }
       if (row.productionstatus == 3) {
        return "已报检";
      }
    },
  },
  {
    label: "工作号:",
    prop: "jobnumber",
  },
  {
    label: "部件图号:",
    prop: "partsdrawingnumber",
  },
  {
    label: "部件名称:",
    prop: "partsdrawingname",
  },
  {
    label: "零件图号:",
    prop: "componentdrawingnumber",
  },
  {
    label: "零件名称:",
    span: 2,
    prop: "componentdrawingname",
  },
  {
    label: "材质:",
    prop: "mrl",
  },
  {
    label: "规格:",
    prop: "mrl",
  },
  {
    label: "长度:",
    prop: "len",
  },
  {
    label: "合计工时:",
    prop: "hjgs",
  },
  {
    label: "报工工时:",
    span:'2',
    prop: "bggs",
  },
  {
    label: "执行班组:",
    span:'2',
    prop: "executiveteam",
  },
  //  {
  //         label: '批次号:',
  //         prop: 'batchno'
  //     },
  {
    label: "焊接方法:",
    span:'2',
    prop: "weldingMethod",
  },
  // {
  //   label: "工序名称:",
  //   span:'2',
  //   prop: "processname",
  // },
  {
    label: "工序信息:",
    span: "2",
    prop: "processinfo",
  },
  {
    label: "工序内容:",
    span: "2",
    prop: "processcontent",
  },
];
// 点击卡片
function goTask() {
  window.sessionStorage.setItem("searchdata",JSON.stringify(search.value));
  // router.push({ name: 'Qualitytesting_ZLJCdetail', state: { params: JSON.stringify(obj) } })
}
</script>

<style scoped>
.center_views > div,
.center_views2 > div {
  width: 47%;
  font-size: 14px;
  text-align: left;
  padding-left: 3%;
  padding-top: 12px;
}
.center_views {
  display: flex;
  flex-wrap: wrap;
  width: 95%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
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

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
