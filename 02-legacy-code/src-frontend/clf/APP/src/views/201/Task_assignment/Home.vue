<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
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
                </div>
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
                <div class="headerview" style="width: 50%">
                  <el-select
                     style="width: 100%"
                    v-model="search.productionstatus"
                    @change="loadData(1)"
                    clearable
                    placeholder="任务状态"
                  >
                    <el-option label="未开工" value="0"></el-option>
                    <el-option label="执行中" value="1"></el-option>
                    <el-option label="已完工" value="2"></el-option>
                    <el-option label="已报检" value="3"></el-option>
                  </el-select>
                </div>
                <!-- <div class="headerview">
                                    <el-input size="default" clearable style="width: 98%;" v-model="search.batchno"
                                        @keyup.enter="loadData(1)" placeholder="批次号">
                                    </el-input>
                                </div> -->
                <div class="headerview">
                  <el-input
                    size="default"
                    style="width: 98%"
                    v-model="search.processserialnumber"
                    @keyup.enter="loadData(1)"
                    placeholder="工序序号"
                  >
                  </el-input>
                </div>
                <div class="headerview">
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
              :pager-count="4"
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
                v-if="row.productionstatus == 1"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 1)"
              >
                派发撤回
              </button>
              <button
                class="btn bgcolor"
                v-if="row.productionstatus == 0"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 2)"
              >
                派工
              </button>
              <button
                class="btn bgcolor"
                v-if="row.productionstatus != 0"
                style="margin-bottom: 10px; margin-right: 10px"
                @click.stop="item_change(row, 3)"
              >
                报工记录
              </button>
            </template>
          </ListCard>
        </div>
      </div>
    </main>
    <!-- 派工 -->
    <el-drawer
      v-model="drawer"
      title="派工"
      :close-on-click-modal="false"
      :with-header="false"
      direction="btt"
      size="90%"
    >
      <template #default>
        <div style="height: 94%; overflow: auto">
          <div
            v-if="is_welder == false"
            class="center_views"
            v-for="(item, index) in Sequence_adjustmentList"
            :key="index"
          >
            <div style="width: 100%">
              执行班组：
              <el-select
                style="width: 70%"
                v-model="item.teamids"
                clearable
                multiple
                filterable
                placeholder="执行班组"
              >
                <el-option
                  v-for="(item, index) in teamsList"
                  :key="index"
                  :label="item.momteamname"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </div>
            <div>工号：{{ item.jobnumber }}</div>
            <div>部件图号：{{ item.partsdrawingnumber }}</div>
            <div>材质：{{ item.mrl }}</div>
            <div>规格：{{ item.specification }}</div>
            <div>零件图号：{{ item.componentdrawingnumber }}</div>
            <div>长度：{{ item.len }}</div>
            <div style="width: 100%">
              零件名称：{{ item.componentdrawingname }}
            </div>
            <div style="width: 100%">工序信息：{{ item.processinfo }}</div>
            <div style="width: 100%">工序内容：{{ item.processcontent }}</div>
          </div>
          <div
            v-if="is_welder == true"
            class="center_views"
            v-for="(item, index) in Sequence_adjustmentList"
            :key="index"
          >
            <div style="width: 100%">
              执行班组：
              <el-select
                style="width: 70%"
                v-model="item.teamids"
                clearable
                multiple
                filterable
                placeholder="执行班组"
              >
                <el-option
                  v-for="(item, index) in teamsList"
                  :key="index"
                  :label="item.momteamname"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </div>
            <div>工号：{{ item.jobnumber }}</div>
            <div>部件图号：{{ item.partsdrawingnumber }}</div>
            <div>材质：{{ item.mrl }}</div>
            <div>规格：{{ item.specification }}</div>
            <div>零件图号：{{ item.componentdrawingnumber }}</div>
            <div>流程号：{{ item.momcodenumber }}</div>
            <div>长度：{{ item.len }}</div>
            <div style="width: 100%">
              零件名称：{{ item.componentdrawingname }}
            </div>
            <div style="width: 100%">工序信息：{{ item.processinfo }}</div>
            <div style="width: 100%">工序内容：{{ item.processcontent }}</div>
            <div style="width: 100%">焊接方法：{{ item.weldingMethod }}</div>
            <div style="width: 100%">
              主焊工：
              <el-select
                style="width: 70%"
                v-model="item.mainWelder"
                clearable
                multiple
                filterable
                placeholder="主焊工"
              >
                <el-option
                  v-for="(item, index) in queryUserTeamInfoList"
                  :key="index"
                  :label="item.name_chs"
                  :value="item.userid"
                >
                </el-option>
              </el-select>
            </div>
            <div style="width: 100%">
              辅助焊工：
              <el-select
                style="width: 70%"
                v-model="item.auxiliaryWelder"
                clearable
                multiple
                filterable
                placeholder="辅助焊工"
              >
                <el-option
                  v-for="(item, index) in queryUserTeamInfoList"
                  :key="index"
                  :label="item.name_chs"
                  :value="item.userid"
                >
                </el-option>
              </el-select>
            </div>
          </div>
          <div style="height: 30px"></div>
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
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
import { ElMessage, ElMessageBox } from "element-plus";
onMounted(() => {
  document.title = "任务派工";
  let datas=JSON.parse(sessionStorage.getItem("searchdata")||'{}');
  Object.assign(search.value, datas);
  let [jobnumber,partsdrawingnumber,componentdrawingnumber] = [datas.jobnumber,datas.partsdrawingnumber,datas.componentdrawingnumber]
  loadData(1);
  get_queryTeamList(); //获取班组选择数据
  queryUserTeamInfo(); //获取用户下拉数据
  get_queryJobnumberList(); //获取工号下拉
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
    selectblur1.value.blur();
    selectblur2.value.blur();
  }
}
// 获取班组下拉数据
async function get_queryTeamList() {
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamList", {},false);
  if (res.status == 200) {
    teamsList.value = res.data || [];
  } else {
    teamsList.value = [];
    ElMessage.error(res.info);
  }
}
// 获取当前班组 用户数据
async function queryUserTeamInfo() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo",
    {},false
  );
  if (res.status == 200) {
    queryUserTeamInfoList.value = res.data;
    team.value = res.team;
    if (res.team) {
      is_welder.value = team.value.momteamname.includes("焊");
    }
  } else {
    queryUserTeamInfoList.value = [];
    ElMessage.error(res.info);
  }
}
//
async function get_queryWeldOrderList(id: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryWeldOrderList",
    { ids: id }
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      res.data.forEach((item: any) => {
        item.teamids = [];
        item.mainWelder = [];
        item.auxiliaryWelder = [];
      });
    }
    Sequence_adjustmentList.value = res.data || [];
  } else {
    Sequence_adjustmentList.value = [];
    ElMessage.error(res.info);
  }
}
// 确定派工
async function tiaoxusaveclick() {
  let datas: any[] = [];
  let teamids: any[] = [];
  let DispatchworkList: any[] = [];
  for (let index = 0; index < Sequence_adjustmentList.value.length; index++) {
    const item = Sequence_adjustmentList.value[index];
    if (item.teamids.length > 0) {
      teamids.push(item);
      //     ElMessage.error('请选择第' + (index + 1) + '个卡片的执行班组'); return
    }
    // 批量派工
    if (!is_welder.value && item.teamids.length == 0) {
      ElMessage.error("请选择第" + (index + 1) + "个卡片的执行班组");
      return;
    }
    // 焊工派工
    if (is_welder.value) {
      if (item.mainWelder.length > 0) {
        DispatchworkList.push(item);
      }
    }
    // 焊工派工
    if (is_welder.value) {
      for (
        let index = 0;
        index < Sequence_adjustmentList.value.length;
        index++
      ) {
        if (Sequence_adjustmentList.value[index].mainWelder) {
          if (
            Sequence_adjustmentList.value[index].mainWelder.some((item:any) =>
              Sequence_adjustmentList.value[index].auxiliaryWelder.includes(
                item
              )
            )
          ) {
            ElMessage.error(
              "第" + (index + 1) + "行的主焊工和辅助焊工不能相同"
            );
            return;
          }
        }
      }
      if (item.teamids.length > 0) {
        datas.push({
          id: item.id,
          qty: item.qty,
          begindate: item.begindate,
          enddate: item.enddate,
          mainWelder: item.mainWelder ? item.mainWelder.join(",") : "",
          weldingMethod: item.weldingMethod,
          auxiliaryWelder: item.auxiliaryWelder
            ? item.auxiliaryWelder.join(",")
            : "",
          teamids: item.teamids.join(","),
        });
      }
    } else {
      datas.push({
        id: item.id,
        qty: item.qty,
        begindate: item.begindate,
        enddate: item.enddate,
        mainWelder: item.mainWelder ? item.mainWelder.join(",") : "",
        weldingMethod: item.weldingMethod,
        auxiliaryWelder: item.auxiliaryWelder
          ? item.auxiliaryWelder.join(",")
          : "",
        teamids: item.teamids.join(","),
      });
    }
  }
    if (datas.length == 0) {
      ElMessage.error("暂无可派工的数据");
      return;
    }
  if (is_welder.value&&teamids.length == 0) {
    ElMessage.error("请至少选择一个执行班组");
    return;
  }
  if (DispatchworkList.length == 0 && is_welder.value) {
    ElMessage.error("请至少选择一个主焊工");
    return;
  }
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/sendWork", datas);
  if (res.status == 200) {
    ElMessage.success("派工成功！");
    Sequence_adjustmentList.value = [];
    drawer.value = false;
    setTimeout(() => {
      loadData(1);
    }, 400);
  } else {
    ElMessage.error(res.info);
  }
}
// 撤回报工
async function withdrawDispatching(row: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/withdrawDispatching",
    { ids: row.id }
  );
  if (res.status == 200) {
    ElMessage.success("撤回成功!");
    setTimeout(() => {
      loadData(1);
    }, 500);
  } else {
    ElMessage.error(res.info);
  }
}
//1撤回  2派工 3报工记录
function item_change(row: any, num: any) {
  if (num == 1) {
    ElMessageBox.confirm("确定要撤回吗？", "温馨提示", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    })
      .then(() => {
        withdrawDispatching(row);
      })
      .catch(() => {});
  } else if (num == 2) {
    if(row.dispatchType == "2" || row.dispatchType == "3"){
      ElMessage.error("外协或外委订单不能派工");
      return;
    }
    drawer.value = true;
    // is_welder==true 焊缝派工 否则就是普通派工
    if (is_welder.value) {
      setTimeout(() => {
        get_queryWeldOrderList(row.id);
      }, 200);
    } else {
      let DispatchworkList :any[]= [];
      DispatchworkList.push({
        momcodenumber: row.momcodenumber,
        id: row.id,
        qty: row.qty,
        begindate: row.begindate,
        enddate: row.enddate || "",
        teamids: [],
        jobnumber: row.jobnumber,
        projectname: row.projectname,
        partsdrawingnumber: row.partsdrawingnumber,
        partsdrawingname: row.partsdrawingname,
        componentdrawingnumber: row.componentdrawingnumber,
        componentdrawingname: row.componentdrawingname,
        mrl: row.mrl,
        weldingMethod: "", //焊接方法
        processcontent: row.processcontent, //工序内容
        mainWelder: "", //主焊工
        auxiliaryWelder: "", //辅助焊工
        specification: row.specification,
        len: row.len,
        processinfo: row.processinfo,
      });
      Sequence_adjustmentList.value = DispatchworkList;
    }
  } else if (num == 3) {
    window.sessionStorage.setItem("searchdata",JSON.stringify(search.value));
    router.push({
      name: "Workreportrecordpg201",
      state: { params: JSON.stringify(row) },
    });
  }
}
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let datas: any = {
    ...search.value,
    searchType: 0,
    currentPage: pagination.pageNumber,
    pageSize: pagination.pageSize,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderListByConditions",
    datas
  );
  if (res.status == 200) {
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

const selectblur1 = ref();
const selectblur2 = ref();
// =========== 1.头部搜索 ===========
let JobnumberList = ref<listType[]>([]); //工号下拉数据
let queryDrawingnumberByJobnumberList = ref<listType[]>([]); //部件图号下拉数据
let queryComponentList = ref<listType[]>([]); //零件图号下拉数据
const router = useRouter();
let drawer = ref(false); //派工弹窗
let loading = ref(false);
let Sequence_adjustmentList = ref<listType[]>([]); //派工列表
let queryUserTeamInfoList = ref<listType[]>([]); //用户下拉选择数据
let team:any = ref({}); //当前人员班组数据
let is_welder = ref<boolean>(false);
//是否是焊缝派工
let teamsList = ref<listType[]>([]); //班组选择数据
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
// 查询
let search = ref<any>({
  processserialnumber: "", //工序序号
  processcontent: "", //工序内容
  productionstatus: "0", //任务状态
  jobnumber: "", //工号
  partsdrawingnumber: "", //部件图号
  componentdrawingnumber: "",
  batchno: "", //批次号
  processname: "", //工序名称
});
interface listType {
  [x: string]: any;
}
// 主列表数据
let listData = ref<listType[]>([]);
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
      }else if (val == "3") {
        return "已报检";
      }
      //  else if (val == '4') {
      //     return '关闭'
      // } else if (val == '11') {
      //     return '已暂停'
      // } else if (val == '12') {
      //     return '结束'
      // }
    },
  },
   {
    label: "生产类型:",
    prop: "dispatchType",
    format: (val: string) => {
      if (val == "2") {
        return "外协";
      } else if (val == "3") {
        return "外委";
      } else{
        return "车间工序";
      }
    },
  },
  {
    label: "开工状态:",
    prop: "canStartStatus",
    format: (val: any, row: any) => {
      if (row.canStartStatus == 1) {
        return "可开工";
      }else{
        return "不可开工";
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
    prop: "componentdrawingname",
  },
  
  {
    label: "流程号:",
    prop: "momcodenumber",
  },
  {
    label: "材质:",
    prop: "mrl",
  },
  {
    label: "规格:",
    prop: "specification",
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
    prop: "bggs",
  },
  {
    label: "WPS号:",
    prop: "momzcwjandhc",
  },
  {
    label: "执行班组:",
    prop: "executiveteam",
  },

  {
    label: "工序名称:",
    prop: "processname",

  },
 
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

</script>

<style scoped>
::v-deep .el-drawer__body {
  padding: 5px;
}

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
