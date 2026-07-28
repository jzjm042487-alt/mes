<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <main class="fx-fill" style="overflow: auto">
      <div class="fill-tabs">
        <div style="width: 100%; margin: auto; position: relative">
          <el-tabs
            v-model="activeName"
            class="demo-tabs"
            @tab-click="handleClick"
          >
            <el-tab-pane label="收料" name="first"></el-tab-pane>
            <el-tab-pane label="记录" name="second"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <!-- 收料 -->
          <div v-show="activeName === 'first'" style="height: 88%;overflow: auto;">
            <div class="materialreceiving_box">
              <div class="fx materialreceiving">
                <div>是否接长管</div>
                <div>
                  <el-switch
                    @change="switch_change"
                    v-model="submitform.switch"
                  />
                </div>
              </div>
                <div class="fx materialreceiving">
                <div><span style="color: red">*</span>转运入库货架:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momTransferWarehouseID"
                    placeholder="入库货架"
                  >
                    <el-option label="分拣库出入库平台" value="6"></el-option>
                    <el-option label="当班库出入库平台" value="7"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>目的仓库:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momDestinationWarehouseID"
                    @change="momDestinationWarehouseIDchange"
                    placeholder="目的仓库"
                  >
                    <el-option label="当班库" value="2"></el-option>
                    <el-option label="分拣库" value="4"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red" v-if="submitform.momDestinationWarehouseID=='2'">*</span>产线:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momLineId"
                    placeholder="产线"
                  >
                    <el-option v-for="(item,index) in teamDataList" :key="index" :label="item.label" :value="item.id"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span> 工号:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momJobNumber"
                    clearable
                    filterable
                    ref="momJobNumberblur"
                    @change="momJobNumber_change"
                    @visible-change="momJobNumberVisible"
                    placeholder="工号"
                  >
                    <el-option
                      v-for="(item, index) in momJobNumberList"
                      :key="index"
                      :label="item.momJobNumber"
                      :value="item.momJobNumber"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>部件图号:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momPartDrawNo"
                    multiple
                    :multiple-limit="submitform.switch ? 1 : 0"
                    @change="momPartDrawNo_change"
                    clearable
                    filterable
                    ref="momPartDrawNoblur"
                    @visible-change="momPartDrawNoVisible"
                    placeholder="部件图号"
                  >
                    <el-option
                      v-for="(item, index) in momPartDrawNoList"
                      :key="index"
                      :label="item.momPartDrawNo"
                      :value="item.momPartDrawNo"
                    ></el-option>
                  </el-select>
                </div>
              </div>
                <div class="fx materialreceiving" >
                <div>部件集合:</div>
                <div style="width: 74%;text-align: left;word-break: break-all" >
                   {{ submitform.Partscollection }}
                </div>
              </div>
              <!-- <div class="fx materialreceiving" v-if="submitform.switch">
                <div>零件图号:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momCompDrawNo"
                    clearable
                    filterable
                    ref="momCompDrawNoblur"
                    @change="momCompDrawNo_change"
                    @visible-change="momCompDrawNoVisible"
                    placeholder="零件图号"
                  >
                    <el-option
                      v-for="(item, index) in momCompDrawNoList"
                      :key="index"
                      :label="item.momCompDrawNo"
                      :value="item.momCompDrawNo"
                    ></el-option>
                  </el-select>
                </div>
              </div> -->
              <div class="fx materialreceiving" v-if="submitform.switch">
                <div><span style="color: red">*</span>接长形式:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momForm"
                    @change="momForm_change"
                    @visible-change="extensionform_change"
                    clearable
                    placeholder="接长形式"
                  >
                    <el-option
                      v-for="(item, index) in momFormList"
                      :key="index"
                      :label="item.momForm"
                      :value="item.momForm"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>材质:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momMaterial"
                    @change="momMaterial_change"
                    clearable
                    placeholder="材质"
                  >
                    <el-option
                      v-for="(item, index) in momMaterialList"
                      :key="index"
                      :label="item.momMaterial"
                      :value="item.momMaterial"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>规格:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momSpecifications"
                    clearable
                    placeholder="规格"
                  >
                    <el-option
                      v-for="(item, index) in momSpecificationsList"
                      :key="index"
                      :label="item.momSpecifications"
                      :value="item.momSpecifications"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>左坡口:</div>
                <div style="width: 74%">
                  <el-select
                    :disabled="submitform.switch ? true : false"
                    style="width: 98%"
                    v-model="submitform.momLeft"
                    placeholder="左坡口"
                  >
                    <el-option label="否" value="0"></el-option>
                    <el-option label="是" value="1"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>右坡口:</div>
                <div style="width: 74%">
                  <el-select
                    :disabled="submitform.switch ? true : false"
                    style="width: 98%"
                    v-model="submitform.momRight"
                    clearable
                    placeholder="右坡口"
                  >
                    <el-option label="否" value="0"></el-option>
                    <el-option label="是" value="1"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>长度:</div>
                <div style="width: 74%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    maxlength="8"
                    v-model.number="submitform.momLength"
                    placeholder="长度"
                  >
                  </el-input>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>数量:</div>
                <div style="width: 74%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    maxlength="5"
                    v-model.number="submitform.momQty"
                    placeholder="数量"
                  >
                  </el-input>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div><span style="color: red">*</span>放料:</div>
                <div style="width: 74%">
                  <el-select
                    style="width: 98%"
                    v-model="submitform.momStock"
                    placeholder="放料"
                  >
                    <el-option label="左" value="10"></el-option>
                    <el-option label="中" value="11"></el-option>
                    <el-option label="右" value="12"></el-option>
                  </el-select>
                </div>
              </div>
              <div class="fx materialreceiving">
                <div>管段属性:</div>
                <div style="width: 74%">
                  <el-select ref="pipepropertyblur" :disabled="submitform.momDestinationWarehouseID==2||submitform.switch"
                    @visible-change="pipepropertyVisible"
                    style="width: 98%" filterable allow-create default-first-option :reserve-keyword="false"
                    v-model="submitform.pipeProperty"
                    placeholder="管段属性"
                  >
                    <el-option label="倒角" value="倒角"></el-option>
                    <el-option label="弯管" value="弯管"></el-option>
                    <el-option label="MPM" value="MPM"></el-option>
                    <el-option label="装配管" value="装配管"></el-option>
                    <el-option label="油包管" value="油包管"></el-option>
                  </el-select>
                </div>
              </div>
            </div>
          </div>

          <!-- 记录 -->
          <el-row
            :gutter="5"
            align="middle"
            justify="space-around"
            class="aside-search"
          >
            <!-- <el-col>
              <div
                style="display: flex; flex-wrap: wrap; padding-bottom: 10px"
                v-if="activeName === 'second'"
              >
                <div class="headerview" style="width: 100%">
                  <el-input
                    size="default"
                    v-model="search.dispatchOrderId_componentDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="任务名称"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template>
                  </el-input>
                </div>
              </div>
            </el-col> -->
            <!-- <el-pagination
              v-if="activeName === 'second'"
              :total="pagination.total"
              :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize"
              @current-change="loadDataclick"
              layout="total, prev, pager, next ,slot"
              background
              small
              style="margin: 0 0 0 auto"
            ></el-pagination> -->
          </el-row>
          <ListCard
            v-if="activeName === 'second'"
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
          </ListCard>
        </div>
      </div>
    </main>
    <el-row
      justify="space-around"
      v-show="activeName === 'first'"
      class="btn-group"
      style="
        position: fixed;
        bottom: 10px;
        width: 100%;
        background-color: white;
      "
    >
      <el-button
        type="primary"
        @click="submit_click(1)"
        size="large"
        style="width: 30%"
        >重置</el-button
      >
      <el-button
        type="primary"
        @click="submit_click(2)"
        size="large"
        style="width: 30%"
        >提交</el-button
      >
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post,$get } from "@/utils/request";
import type { TabsPaneContext } from "element-plus";
import { ElMessage,ElMessageBox } from 'element-plus';
import utils from "@/utils/utils";
let activeName = ref("first"); //first
const router = useRouter();
const route = useRoute();
const teamDataList:any=ref([]) //产线下拉数据
let pipepropertyblur= ref()
const handleClick = (tab: TabsPaneContext, event: Event) => {
  if (tab.index == "1") {
    pagination.pageNumber = 1;
    loadData(1);
  }
};

onMounted(() => {
  document.title = "103收料";
  let params = {};
  params = route.query;
  getPartOrderData(0, ""); //查询工号数据
  get_teamData(); //获取产线
});

// 是否接长管切换
function switch_change(e: any) {
  // submitform.momPartDrawNo=''
  submitform.pipeProperty=''
  if (!e) {
    submitform.momForm= ""
    submitform.momCompDrawNo = "";
    // submitform.Partscollection=''
  } else {
    submitform.momLeft = "0";
    submitform.momRight = "0";
  }
}
// 工号触发
function momJobNumber_change(e: any) {
  submitform.Partscollection="";
  submitform.momPartDrawNo = [];
  momPartDrawNoList.value = [];
  submitform.momCompDrawNo = "";
  momCompDrawNoList.value = [];
  submitform.momForm = "";
  momFormList.value = [];
  submitform.momMaterial = "";
  momMaterialList.value = [];
  if (e) {
    getPartOrderData(1, e); //查询部件图号数据
  }
}
// 仓库选择
function momDestinationWarehouseIDchange(e: any) {
 submitform.momLineId=''
if(e==2){
 submitform.pipeProperty=''
}
}
// 选择部件图号事件
function momPartDrawNo_change(e: any) {
  momCompDrawNoList.value = [];
  submitform.momCompDrawNo = "";
  submitform.momMaterial = "";
  momMaterialList.value = [];
  if (e.length > 0) {
    getCompData(e);
    getMaterOrSpeData(0);
    
    // if(submitform.switch==true){
       getPartData()
    // }
  }else{
    submitform.Partscollection=''
  }
}
// 零件图号选择
function momCompDrawNo_change(e: any) {
  submitform.momForm = "";
  momFormList.value = [];
}
// 接长形式触发
function extensionform_change(visible) {
  if (
    submitform.momJobNumber &&
    submitform.momPartDrawNo &&visible
  ) {
    getMomFormData();
  } 
}
// 接长形式选择事件
function momForm_change(e: any) {
  if (e) {
    momFormList.value.forEach((item:any)=>{
      if (item.momForm == e) {
        submitform.momLength = item.momLength;
      }
    })
    getMaterOrSpeData(0);
  }else{
    submitform.momLength = '';
  }
}
// 选择材质事件
function momMaterial_change(e: any) {
  momSpecificationsList.value = [];
  submitform.momSpecifications = "";
  if (e) {
    getMaterOrSpeData(1);
  }
}
// 清除数据
function deldata() {
  submitform.momQty=''
}
// 重置
async function submit_click(e: any) {
  if (e == 1) {
    ElMessageBox.confirm("填写的数据将会被清空，确定要重置吗？", "温馨提示", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    }).then(() => {
        deldata();
      }).catch(() => {});
  } else {
   if (!submitform.momTransferWarehouseID) {
      ElMessage.error("请选择转运入库货架");
      return;
    }
    if (!submitform.momDestinationWarehouseID) {
      ElMessage.error("请选择目的仓库");
      return;
    }
    if (submitform.momDestinationWarehouseID=='2'&&!submitform.momLineId) {
      ElMessage.error("请选择产线");
      return;
    }
    if (!submitform.momJobNumber) {
      ElMessage.error("请选择工号");
      return;
    }
    if (submitform.momPartDrawNo.length == 0) {
      ElMessage.error("请选择部件图号");
      return;
    }
    // if (submitform.switch && !submitform.momCompDrawNo) {
    //   ElMessage.error("请选择零件图号");
    //   return;
    // }
    if (submitform.switch && !submitform.momForm) {
      ElMessage.error("请选择接长形式");
      return;
    }
    if (!submitform.momMaterial) {
      ElMessage.error("请选择材质");
      return;
    }
    if (!submitform.momSpecifications) {
      ElMessage.error("请选择规格");
      return;
    }
    if (submitform.momLength == "") {
      ElMessage.error("请输入长度");
      return;
    }
    if (submitform.momQty == "") {
      ElMessage.error("请输入数量");
      return;
    }
    if (submitform.momStock == "") {
      ElMessage.error("请选择放料");
      return;
    }
    let datas:any= { ...submitform };
    datas.momIsPip = datas.switch ? 1 : 0;
    datas.momPartDrawNo = datas.Partscollection?datas.Partscollection:datas.momPartDrawNo.join(",");
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/materialReceiving103/saveData",datas,true);
    if (res.status == 200) {
      ElMessage.success(res.info);
      deldata()
    } else {
      ElMessage.error(res.info || "提交失败" + res.status);
    }
  }
}
// 获取产线下拉数据 http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData
async function get_teamData(){
  let res = await $get("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProductionLineData103",false);
  if (res.status == 200) {
    let arrlist=[]
    if(res.data.length>0){
      res.data.forEach((item: any) => {
       if(item.label=='103'){
        arrlist=item.children
       }
      });
    }
    const targetItems = arrlist.filter((item:any) =>item.id === '5c74fbb4-97c7-45c1-84cc-68dc95d35f0f');
    teamDataList.value= targetItems.flatMap((item:any) => item.children || []).filter(item =>item.label.includes("对接") ); 
  } else {
    teamDataList.value = [];
    ElMessage.error(res.info || "查询产线数据失败");
  }
}

// 查询部件集合数据
async function getPartData() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialReceiving103/getPartData",
    { 
      momJobNumber: submitform.momJobNumber,
      momPartDrawNo: submitform.momPartDrawNo.join(",") 
    },
    false
  );
  if (res.status == 200) {
    submitform.Partscollection=res.data?res.data.momPartDrawNo:''
    getMomFormData()
  } else {
    momCompDrawNoList.value = [];
    ElMessage.error(res.info || "查询部件集合数据失败");
  }
}
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialReceiving103/getData",
    {}
  );
  if (res.status == 200) {
    if (res.data) {
      res.data.forEach((item: any) => {
        item.specifications = item.momSpecifications + "/" + item.momMaterial;
        (item.momExecuteTime = item.momExecuteTime
          ? utils.js_date_time(item.momExecuteTime)
          : ""),
          (item.momLength = "L=" + item.momLength);
      });
    }
    listData.value = res.data || [];
  } else {
    listData.value = [];
    ElMessage.error(res.info || "查询记录数据失败");
  }
}
// 查询工号、部件图号数据
async function getPartOrderData(status, momJobNumber) {
  let data:any = {};
  if (status == 0) {
    data.status = status;
  } else {
    (data.status = status), (data.momJobNumber = momJobNumber);
  }
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialReceiving103/getPartOrderData",
    data,
    true
  );
  if (res.status == 200) {
    if (status == 0) {
      momJobNumberList.value = res.data || [];
    } else {
      momPartDrawNoList.value = res.data || [];
    }
  } else {
    if (status == 0) {
      momJobNumberList.value = [];
    } else {
      momPartDrawNoList.value = [];
    }
    ElMessage.error(res.info || "查询工号，部件图号数据失败");
  }
}
// 查询零件图号数据
async function getCompData(momPartDrawNo) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialReceiving103/getCompData",
    { momPartDrawNo: momPartDrawNo.join(",") },
    false
  );
  // console.log('零件图号数据',res)
  if (res.status == 200) {
    momCompDrawNoList.value = res.data || [];
  } else {
    momCompDrawNoList.value = [];
    ElMessage.error(res.info || "查询零件图号数据失败");
  }
}
// 查询接长形式数据
async function getMomFormData() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialReceiving103/getMomFormData",
    {
      momJobNumber: submitform.momJobNumber,
      momPartDrawNo: submitform.Partscollection||submitform.momPartDrawNo.join(","),
      momCompDrawNo: submitform.momCompDrawNo,
    },
    false
  );
  if (res.status == 200) {
    momFormList.value = res.data || [];
  } else {
    momFormList.value = [];
    ElMessage.error(res.info || "查询接长形式数据失败");
  }
}
// 查询材质，规格数据
async function getMaterOrSpeData(status) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialReceiving103/getMaterOrSpeData",
    {
      momMaterial: submitform.momMaterial || "",
      momPartDrawNo: submitform.momPartDrawNo.join(","),
      status: status,
    },
    false
  );
  if (res.status == 200) {
    if (status == 0) {
      momMaterialList.value = res.data || [];
    } else {
      momSpecificationsList.value = res.data || [];
    }
  } else {
    if (status == 0) {
      momMaterialList.value = [];
    } else {
      momSpecificationsList.value = [];
    }
    ElMessage.error(res.info || "查询材质，规格数据失败");
  }
}
// function loadDataclick(e: any) {
//   pagination.pageNumber = e;
//   loadData("");
// }
// =========== 2.主体列表 ===========
let submitform = reactive({
  pipeProperty:'',
  Partscollection:'', //部件集合
  switch: true, //开关 默认开启
  momJobNumber: "", //工号
  momPartDrawNo: [], //部件图号
  momCompDrawNo: "", //零件图号
  momForm: "", //接长形式
  momMaterial: "", //材质
  momSpecifications: "", //规格
  momLeft: "0", //左坡口
  momRight: "0", //右坡口
  momLength: "", //长度
  momQty: "", //数量
  momStock: "", //放料
  momTransferWarehouseID: "", //入库货架
  momDestinationWarehouseID: "", //目的仓库
  momLineId:''
});
interface listType {
  [x: string]: any;
}
let loading = ref(false);
let momJobNumberList = ref<listType[]>([]); //工号下拉数据
let momPartDrawNoList = ref<listType[]>([]); //部件图号下拉数据
let momCompDrawNoList = ref<listType[]>([]); //零件图号下拉数据
let momFormList = ref<listType[]>([]); //零件图号下拉数据
let momMaterialList = ref<listType[]>([]); //材质下拉数据
let momSpecificationsList = ref<listType[]>([]); //规格下拉数据
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
const momJobNumberblur = ref(); //工号
const momPartDrawNoblur = ref(); //部件图号
const momCompDrawNoblur = ref(); //零件图号
let listData = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "工作号:",
    prop: "momJobNumber",
  },
  {
    label: "放料:",
    prop: "momStock",
    format: (val: string) => {
      if (val == "10") {
        return "左";
      } else if (val == "11") {
        return "中";
      } else if (val == "12") {
        return "右";
      }
    },
  },
  {
    label: "部件图号:",
    span: "2",
    prop: "momPartDrawNo",
  },
  {
    label: "规格/材质:",
    span: "2",
    prop: "specifications",
  },
  {
    label: "执行时间:",
    span: "2",
    prop: "momExecuteTime",
  },
  {
    label: "左坡口:",
    prop: "momLeft",
    format: (val: string) => {
      if (val == "0") {
        return "否";
      } else if (val == "1") {
        return "是";
      }
    },
  },
  {
    label: "右坡口:",
    prop: "momRight",
    format: (val: string) => {
      if (val == "0") {
        return "否";
      } else if (val == "1") {
        return "是";
      }
    },
  },
  {
    label: "长度:",
    prop: "momLength",
  },
  {
    label: "数量:",
    prop: "momQty",
  },
  {
    label: "转运入库货架:",
    span: "2",
    prop: "momTransferWarehouseID",
    format: (val: string) => {
      if (val == "6") {
        return "分拣库出入库平台";
      } else if (val == "7") {
        return "当班库出入库平台";
      } 
    },
  },
  {
    label: "目的仓库:",
    prop: "momDestinationWarehouseID",
    format: (val: string) => {
      if (val == "3") {
        return "当班库";
      } else if (val == "4") {
        return "分拣库";
      } 
    },
  },
];

// 工号去除聚焦
function momJobNumberVisible(data) {
  if (!data) {
    momJobNumberblur.value.blur();
  }
}
// 管段属性 去除聚焦
function pipepropertyVisible(data) {
  if (!data) {
    pipepropertyblur.value.blur();
  }
}
// 部件图号去除聚焦
function momPartDrawNoVisible(data) {
  if (!data) {
    momPartDrawNoblur.value.blur();
  }
}
// 零件图号去除聚焦
function momCompDrawNoVisible(data) {
  if (!data) {
    momCompDrawNoblur.value.blur();
  }
}

// 点击卡片
function goTask(obj: any) {
  return;
}
</script>

<style scoped>
  
.materialreceiving > div:nth-child(1) {
  width: 90px;
  text-align: left;
}
.materialreceiving {
  width: 100%;
  align-items: center;
  justify-content: space-between;
  padding-top: 15px;
}
.materialreceiving_box {
  width: 94%;
  margin: auto;
}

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
