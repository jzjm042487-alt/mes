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
                     <el-select style="width: 98%" v-model="search.momCategory" @change="loadData(1)" clearable placeholder="问题分类">
                        <el-option
                        v-for="(item, index) in wtflList"
                        :key="index"
                        :label="item.dictionaryTip"
                        :value="item.dictionaryTip"
                        ></el-option>
                    </el-select>
                </div>
                <div class="headerview">
                     <el-select style="width: 98%" v-model="search.momStatus" @change="loadData(1)" clearable placeholder="状态">
                        <el-option label="待处理" value="0"></el-option>
                        <el-option label="已关闭" value="1"></el-option>
                    </el-select>
                </div>
              
                <div class="headerview" style="width: 100%;justify-content: space-between;">
                     <div style="width: 65%">
                        <DateRange @submit="DateRangeChange"  :search="false" ></DateRange>
                     </div>
                    <div>
                        <el-button type="" @click="addProblemManagement">新增</el-button>
                         <el-button type="primary" @click="loadData(1)">查询</el-button>
                    </div>
                </div>
              </div>
            </el-col>
            <el-pagination
              :total="pagination.total"
              :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize"
              @current-change="loadDataclick"
              layout="total, prev, pager, next ,slot"
              background
              small
              style="margin: 0 0 0 auto"
            ></el-pagination>
          </el-row>
          <ListCard
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
           <template #default="{ row }">
            <el-button type="primary"  style=" margin-bottom: 10px" @click.stop="savedetail(row,1)">查看详情</el-button>
              <el-button type="danger" v-if="row.momStatus!=1" style=" margin-bottom: 10px" @click.stop="closeProblem(row)">关闭问题</el-button>
            </template>
          </ListCard>
        </div>
      </div>
    </main>
    <!-- 关闭数据 -->
      <el-drawer v-model="detailshow" direction="btt" size="75vh" :close-on-click-modal="false"
                :with-header="false" class="drawer-header" title="查看">
                <div style="position: relative;">
                    <div class="checkShow_header">
                        <div>确认关闭问题</div>
                        <div @click="closedetailshow" class="checkShow_close"><el-icon
                                size="22"><el-icon-close /></el-icon></div>
                    </div>
                </div>
                <div style="height: 35px;"></div>
               <div class="flex submitform">
                 <div>关闭时间：</div>
                 <div>{{closeform.momCloseTime}}</div>
               </div>
                <div class="flex submitform">
                    <div>关闭人：</div>
                    <div>{{closeform.momClosePersonName}}</div>
                </div>
                 <div class="flex submitform">
                    <div>关闭班组：</div>
                    <div>
                         <el-select ref="selectblur" @change="changeTeam"  @visible-change="momallocationidVisible" filterable v-model="closeform.momTeamId" 
                                    style="width: 100%" placeholder="请选择">
                             <el-option v-for="(item, index) in TeamList" :key="item.id" :label="item.momTeamName" :value="item.id"></el-option>
                          </el-select>
                    </div>
                </div>
                <div class="flex submitform">
                    <div>关闭说明：</div>
                    <div>
                         <el-input maxlength="200" show-word-limit v-model="closeform.momCloseReason" placeholder="请输入关闭说明" type="textarea" :rows="5"></el-input>
                    </div>
                </div>
                
                <div class="dialog-footer">
                    <el-button style="width: 35%;" @click="closedetailshow" type="" >取消</el-button>
                    <el-button style="width: 35%;" @click="closeProblemSubmit" type="danger">确认关闭</el-button>
                </div>
      </el-drawer>
       <!-- 详情 -->
      <el-drawer v-model="detailpopup" direction="btt" size="80vh" :close-on-click-modal="false"
                :with-header="false" class="drawer-header" title="查看">
               <div style="position: relative;">
                    <div class="checkShow_header">
                        <div>问题详情</div>
                        <div @click="detailpopup = false" class="checkShow_close"><el-icon
                                size="22"><el-icon-close /></el-icon></div>
                    </div>
                </div>
                <div style="height: 35px;"></div>
               <div class="flex submitform">
                 <div>问题分类：</div>
                 <div>{{itemdetaildata.momCategory}}</div>
               </div>
                <div class="flex submitform">
                    <div>问题状态：</div>
                    <div>
                        <el-tag type="danger" v-if="itemdetaildata.momStatus==0">待处理</el-tag>
                        <el-tag type="success" v-if="itemdetaildata.momStatus==1" >已关闭</el-tag>
                    </div>
                </div>
                 <div class="flex submitform">
                    <div>提交时间：</div>
                    <div>{{itemdetaildata.momQuestionTime}}</div>
                </div>
                 <div class="flex submitform">
                    <div>提交班组：</div>
                    <div>{{itemdetaildata.momTeamName}}</div>
                </div>
                 <div class="flex submitform">
                    <div>提交人：</div>
                    <div>{{itemdetaildata.momCreateEditCreatedBy}}</div>
                </div>
                <div class="flex submitform">
                    <div>问题描述：</div>
                    <div>{{ itemdetaildata.momDescription }}</div>
                </div>
                 <div class="flex submitform">
                    <div>问题附件：</div>
                    <div>
                         <van-uploader v-if="itemdetaildata?.attachmentIds?.length > 0" v-model="itemdetaildata.attachmentIds" :max-count="1" :deletable="false"  preview-size="5rem" />
                        <span v-else>暂无附件</span>
                    </div>
                </div>
                <el-divider content-position="left" v-if="itemdetaildata.momStatus==1">关闭信息</el-divider>
                 <div class="flex submitform" v-if="itemdetaildata.momStatus==1">
                    <div>关闭人：</div>
                    <div>
                        {{itemdetaildata.momClosePersonName}}
                    </div>
                </div>
                  <div class="flex submitform" v-if="itemdetaildata.momStatus==1">
                    <div>关闭时间：</div>
                    <div>
                        {{itemdetaildata.momCloseTime}}
                    </div>
                </div>
                 <div class="flex submitform" v-if="itemdetaildata.momStatus==1">
                    <div>关闭说明：</div>
                    <div>
                        {{itemdetaildata.momCloseReason}}
                    </div>
                </div>
      </el-drawer>
  </div>
</template>

<script setup lang="ts">
 import DateRange from "@/components/DateRange.vue";
import { ref, reactive, onMounted, onUnmounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post,$get,$put } from "@/utils/request";
import utils from '@/utils/utils'
import { TabsPaneContext, ElMessage } from "element-plus";
onUnmounted(() => {
  if (timer) clearInterval(timer)
  timer = null
})
onMounted(() => {
  document.title = "问题管理";
  // 获取其他页面传过来的筛选条件
  let params = {};
  params = route.query;
  // 获取缓存的筛选条件
  let [searchdaata] = [sessionStorage.getItem("searchdaata")];
  if (searchdaata) {
    Object.assign(search.value, JSON.parse(searchdaata));
    // activeName.value = search.value.taskStatus == 2 ? "first" : "second";
  }
  actionUrl.value = location.host;
  sessionStorage.removeItem("searchdaata");
  get_wtflListdata() //获取问题类型下拉数据
  loadData(1)
});
let actionUrl = ref(""); //当前域名
let wtflList = ref<any>([]); //问题类型下拉列表
let detailshow = ref(false); //关闭抽屉
let detailpopup = ref(false); //详情弹窗
let loading = ref(false);
let itemdetaildata = ref<any>({}); //详情数据
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
let search = ref<any>({
  momCategory: "", //问题分类
  momStatus: "0", //状态 0:待处理,1:已关闭
  momQuestionTimeStart: "", //提问时间开始
  momQuestionTimeEnd: "", //提问时间结束
 
});
const router = useRouter();
const route = useRoute();
let closeform = ref<any>({
  momTeamId: "", //班组id
  momTeamName: "", //班组名称
  momCloseReason: "", //关闭说明
  momClosePersonName: "", //关闭人名称
  momCloseTime: "", //关闭时间
  momClosePersonId: "", //关闭人id
});
let timer: number | null = null
const startTimeTick = () => {
  // 先立即赋值一次
  closeform.value.momCloseTime = utils.getTime()
  // 定时器循环刷新
  timer = window.setInterval(() => {
    closeform.value.momCloseTime = utils.getTime()
  }, 1000)
}
const selectblur = ref();
function momallocationidVisible(data: any) {
    if (!data) {
        selectblur.value.blur();
    }
}
// 提问班组改变时，获取班组班组名称
function changeTeam(data: any) {
    if (data) {
        closeform.value.momTeamName = TeamList.value.find((item: any) => item.id == data).momTeamName;
    }
}
// 点击新增按钮
function addProblemManagement(){
     router.push({
      name: "AddProblemManagement",
      state: { params: '' },
    });
}
// 问题关闭提交按钮
async function closeProblemSubmit(){
    if(!closeform.value.momCloseReason){
        ElMessage.error("请输入关闭说明")
        return
    }
    let datas={...closeform.value}
    datas.id=itemdetaildata.value.id
    await $post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/closeProblem", datas).then((res) => {
     if(res.status == 200) { 
        ElMessage.success(res.info)
        closedetailshow()
        loadData(1)
     }else { 
      ElMessage.error(res.info)
     }
    });
}
// 点击查看详情按钮
async function savedetail(row: any,type:any) {
    await $post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryDataById", {id: row.id}).then((res) => {
     if(res.status == 200) { 
        res.data.momQuestionTime = utils.js_date_time(res.data.momQuestionTime);
        res.data.momCloseTime = utils.js_date_time(res.data.momCloseTime);
        if(res.data.attachmentIds){ 
            res.data.attachmentIds=res.data.attachmentIds.map((item: any) => {
                return {
                        id: item,
                        url:"http://" + actionUrl.value + "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +item,
                        isImage: true,
                }
            })
        }else{
            res.data.attachmentIds=[]
        }
        itemdetaildata.value = res.data || {}
        // 1详情打开弹窗  2关闭的时候不打开详情弹窗
        if(type==1){
          detailpopup.value = true;
        }
     }else { 
      ElMessage.error(res.info)
     }
     
    });
}
// 点击关闭问题按钮
function closeProblem(row: any) {
    itemdetaildata.value = row || {}
    detailshow.value = true;
    startTimeTick()
    getDefaultLoginPersonAndTeam()
    savedetail(row,2)
}
// 关闭问题弹窗
function closedetailshow(){
    closeform.value = utils.resetForm(closeform.value)
    detailshow.value = false;
}
 // 选择日期区间
  function DateRangeChange(values:any) {
    if(values[0]!=''){
      search.value.momQuestionTimeStart=values[0]+' '+'00:00:00'
      search.value.momQuestionTimeEnd=values[1]+' '+'23:59:59'
    }else{
      search.value.momQuestionTimeStart=''
      search.value.momQuestionTimeEnd=''
    }
    loadData(1)
    
    }
    // 获取问题类型下拉数据
     async function get_wtflListdata() {
       await $put("/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/79b90909-b200-4247-b679-2716f8ee1e70", {}).then((res) => {
                wtflList.value = res.returnValue ? res.returnValue.dgmomglhqyzdsjs : []
        });
    }
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let datas: any = {
    ...search.value,
    currentPage: pagination.pageNumber,
    pageSize: pagination.pageSize,
  };

  let res = await $post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryData", datas);
  if(res.status == 200){
    res.data.forEach((item: any) => {
      item.momQuestionTime = utils.js_date_time(item.momQuestionTime);
    })
    listData.value = res.data;
    pagination.total = res.total;
  }else{
    ElMessage.error(res.info || "接口执行失败！");
  }
  // selectblur.value.blur()

}
// 根据当前登录人
   async function getDefaultLoginPersonAndTeam() {
      await $get("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryTeamData").then((res) => {
        //   console.log('根据当前登录人',res)
          if (res.status == 200) {
            TeamList.value = res.allTeams||[];
                closeform.value.momTeamId = res.userTeams.length>0?res.userTeams[0].id || "" : "";
                closeform.value.momTeamName = res.userTeams.length>0?res.userTeams[0].momTeamName || "" : "";
          }
        });
      await $get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam").then((res) => {
          if (res.status == 200) {
                closeform.value.momClosePersonId = res.data[0].id;
                closeform.value.momClosePersonName = res.data[0].employeename;
          }
        });
    }
function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData(0);
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any;
}
let listData = ref<listType[]>([]);
let TeamList: any = ref([]); //班组下拉数据
// 卡片字段
let fieldConf = [
  {
    label: "问题分类:",
    prop: "momCategory",
  },
  {
    label: "状态:",
    prop: "momStatus",
     format: (val: string) => {
      if (val == "0") {
        return "待处理";
      } else if (val == "1") {
        return "已关闭";
      } 
    },
  },
  {
    label: "提交时间:",
    span: "2",
    prop: "momQuestionTime",
  },
  {
    label: "提交班组:",
    prop: "momTeamName",
  },
  {
    label: "提交人:",
    prop: "momCreateEditCreatedBy",
  },
  {
    label: "问题描述:",
    span: "2",
    prop: "momDescription",
  },
  
 
];

// 点击卡片
function goTask(obj: any) {

}
</script>

<style scoped>
:deep(.el-overlay){
    z-index: 99!important;
}
.dialog-footer{
    width: 100%;
    display: flex;
    justify-content: space-around;
    position: absolute;
    bottom: 25px;
    left: 0;
}
.submitform{
    margin-bottom: 20px;
    font-size: 14px;
}
.submitform>div:nth-child(2) {
  width: 80%;
  text-align: left;
}
.checkShow_close {
    position: absolute;
    right: 0px;
    top: 0px
}

.checkShow_header {
    width: 100%;
    position: absolute;
    top: 0;
    right: 0;
    background-color: white;
    font-size: 17px;
    padding-bottom: 10px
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
