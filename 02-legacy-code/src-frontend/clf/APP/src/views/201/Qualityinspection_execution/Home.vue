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
                    @change="JobnumberList_change"
                    clearable
                    ref="selectblur1" @visible-change="momallocationidVisible"
                    placeholder="工号"
                  >
                    <el-option
                      v-for="(item, index) in JobnumberList"
                      :key="index"
                      :label="item.momjobnumber"
                      :value="item.momjobnumber"
                    ></el-option>
                  </el-select>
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
                <div class="headerview">
                  <el-select
                    style="width: 100%"
                    v-model="search.qcTaskStatus"
                    @change="loadData(1)"
                    clearable
                    placeholder="任务状态"
                  >
                    <el-option label="未检查" value="0"></el-option>
                    <el-option label="待出报告" value="1"></el-option>
                    <el-option label="完成检查" value="2"></el-option>
                  </el-select>
                </div>
                <div class="headerview">
                  <el-select
                    style="width: 98%"
                    v-model="search.physicalcheckuser"
                    @change="loadData(1)"
                    ref="selectblur" @visible-change="momallocationidVisible"
                    clearable
                    filterable
                    placeholder="检查人"
                  >
                    <el-option
                      v-for="(item, index) in queryTeamUserList"
                      :key="index"
                      :label="item.name_chs"
                      :value="item.name_chs"
                    ></el-option>
                  </el-select>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    v-model="search.processname"
                    @keyup.enter="loadData(1)"
                    placeholder="工序名称"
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
              :total="pagination.total" :pager-count="4" 
              :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize"
              @current-change="loadDataclick"
              layout="total, prev, pager, next ,slot"
              background
              size="small"
              style="margin: 0 0 0 auto"
            ></el-pagination>
          </el-row>
          <!-- @click-card="goTask" -->
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
            <template #default="{ row }">
              <button
                class="btn bgcolor"
                v-if="row.inspectionTime > 1"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 6)"
              >
                驳回记录
              </button>
              <button
                class="btn bgcolor"
                v-if="row.qcTaskStatus != 0"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 5)"
              >
                撤回
              </button>
              <button
                class="btn bgcolor"
                v-if="row.qcTaskStatus == 0||row.qcTaskStatus == null"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 4)"
              >
                {{ row.qcpointtype != "" && row.momzcwjandhc
                  ? "实物检查(审)"
                  : "实物检查"}}
              </button>
              <button
                class="btn bgcolor"
                v-if="row.qcTaskStatus != 2"
                style="margin-right: 10px; margin-bottom: 10px"
                @click.stop="item_change(row, 1)"
              >
                报告出具
              </button>
              <!-- <button
                class="btn bgcolor"
                v-if="row.qcTaskStatus == 1"
                style="margin-bottom: 10px; margin-right: 10px"
                @click.stop="item_change(row, 2)"
              >
                完成检查
              </button> -->
              <button
                class="btn bgcolor"
                style="margin-bottom: 10px"
                @click.stop="item_change(row, 3)"
              >
                表单记录
              </button>
              <button
                v-if="row.qcTaskStatus != 2"
                class="btn bgcolor"
                style="margin-bottom: 10px; margin-left: 10px"
                @click.stop="item_change(row, 7)"
              >
                完成检査
              </button>
            </template>
          </ListCard>
        </div>
      </div>
    </main>

    <!-- 驳回 -->
    <el-drawer
      v-model="reject"
      title="实物检查"
      :zIndex="2000"
      :with-header="false"
      :close-on-click-modal="false"
      direction="btt"
      size="80%"
    >
      <template #default>
        <div style="font-size: 16px; padding-bottom: 10px">实物检查</div>
        <div class="physicalInspection">
          <div>工号：{{ handleRowClickdata.jobnumber }}</div>
          <div>部件图号：{{ handleRowClickdata.partsdrawingnumber }}</div>
          <div>零件图号：{{ handleRowClickdata.componentdrawingnumber }}</div>
          <div>零件名称：{{ handleRowClickdata.componentdrawingname }}</div>
          <div>工序信息：{{ handleRowClickdata.processinfo }}</div>
          <div>工序内容：{{ handleRowClickdata.processcontent }}</div>
          <div>报检次数：{{ reject_data.inspectionTime || "0" }}</div>
           <div>报检备注：{{ reject_data.inspectionRemark || "-" }}</div>
          <div class="header_center" style="display: flex; align-items: center;">
            备注：
            <el-input
              style="width: 70%; padding-left: 20px"
              type="textarea"
              v-model="reject_data.rejectReason"
              clearable
              placeholder="备注"
            ></el-input>
          </div>
          <div
            class="header_center"
            style="width: 100%; padding-bottom: 0; align-items: center"
          >
            上传图片：
            <div v-if="reject_data.fileList.length > 0">
              <van-uploader
                v-model="reject_data.fileList"
                :max-count="1"
                :deletable="true"
                preview-size="4rem"
              />
            </div>
            <div v-if="reject_data.fileList.length < 5">
              <van-uploader
                :after-read="afterRead"
                :before-read="beforeRead"
                :multiple="false"
                 accept="image/*"
                :max-count="1"
              >
                <van-button icon="plus" size="small" type="primary"
                  >上传</van-button
                >
              </van-uploader>
            </div>
          </div>
        </div>
        <!-- 底部按钮 -->
        <div style="position: absolute; left: 0; bottom: 50px; width: 100%">
          <el-row
            justify="space-around"
            class="btn-group"
            style="width: 80%; margin: auto"
          >
            <el-button
              type="primary"
              @click="reject_change(1)"
              style="width: 30%"
              >取消</el-button
            >
            <el-button
              type="primary"
              @click="physicalInspection_change(2)"
              style="width: 30%"
              >合格</el-button
            >
            <el-button
              type="danger"
              @click="reject_change(2)"
              style="width: 30%"
              >驳回</el-button
            >
          </el-row>
        </div>
      </template>
    </el-drawer>

    <!-- 驳回记录 -->
    <el-drawer
      v-model="Reasonforrejection"
      title="驳回记录"
      :zIndex="2000"
      :with-header="false"
      :close-on-click-modal="true"
      direction="btt"
      size="70%"
    >
      <template #default>
        <div style="font-size: 16px; padding-bottom: 10px">驳回记录</div>
        <div style="height: 94%; overflow: auto">
          <div
            class="physicalInspection"
            v-for="(item, index) in ReasonforrejectionList"
            :key="index"
          >
            <div class="fx">
              <div style="width: 50%">驳回次数：{{ item.inspectionTime }}</div>
              <div style="width: 50%">
                是否撤回：
                <el-tag
                  v-if="item.momiswithdraw == '0' || item.momiswithdraw == null"
                  type="danger"
                  effect="dark"
                  >否</el-tag
                >
                <el-tag
                  v-if="item.momiswithdraw == '1'"
                  type="success"
                  effect="dark"
                  >是</el-tag
                >
              </div>
            </div>
            <div>驳回时间：{{ item.create_date }}</div>
            <div>驳回原因：{{ item.rejectReason || "-" }}</div>
            <div v-if="item.fileList.length > 0">
              驳回图片：
              <van-uploader
                v-model="item.fileList"
                :max-count="1"
                :deletable="false"
                preview-size="3rem"
              />
            </div>
            <div
              style="display: flex; justify-content: center"
              v-if="
                item.momiswithdraw != 1 &&
                ReasonforrejectionList.length - 1 == index
              "
            >
              <el-button type="primary" @click="withdrawRejectInspection(item)"
                >撤回</el-button
              >
            </div>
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
import { $del, $post ,$get,$put} from "@/utils/request";
import axios from "axios";
import { ElMessage, ElMessageBox, ElLoading } from "element-plus";

onMounted(() => {
  document.title = "质检执行";
  actionUrl.value = location.host;
  let datas=sessionStorage.getItem("searchdata")||'{}';
  Object.assign(search.value, JSON.parse(datas));
  search.value.qcTaskStatus = search.value.qcTaskStatus || "0";
  loadData(1);
  let [jobnumber,partsdrawingnumber,componentdrawingnumber]=[search.value.jobnumber,search.value.partsdrawingnumber,search.value.componentdrawingnumber]
  getDefaultLoginPersonAndTeam(); //获取当前登录人信息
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

// =========== 1.头部搜索 ===========
const router = useRouter();
const employeenamedata :any= ref({}); //当前登录人信息
let fileList = ref<listType[]>([]); //文件上传
let queryTeamUserList = ref<listType[]>([]); //检查人数据
let actionUrl = ref(""); //获取当前浏览器地址
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});

function momallocationidVisible(data) {
  if (!data) {
    selectblur.value.blur();
     selectblur1.value.blur();
      selectblur2.value.blur();
  }
}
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
// 获取当前登录人姓名
async function getDefaultLoginPersonAndTeam() {
  let res = await $get(
    "/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam",false
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      get_queryTeamUserList(res.data[0].id);
    } else {
      ElMessage.error("获取当前登录人失败！");
      return;
    }
  } else {
    ElMessage.error(res.info);
    return;
  }
}
// 查询检查人下拉数据
async function get_queryTeamUserList(id) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryTeamUserList",
    {},
    false
  );
  if (res.status == 200) {
    queryTeamUserList.value = res.data || [];
    if (queryTeamUserList.value.length > 0) {
      queryTeamUserList.value.forEach((item: any) => {
        if (item.userid == id) {
          employeenamedata.value = item;
        }
      });
    }
  } else {
    queryTeamUserList.value = [];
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
// 图片上传前
const beforeRead = (file: any) => {
  //   if (file.type !== 'image/jpeg') {
  //     ElMessage.error('请上传 jpg 格式图片');return
  //     return false;
  //   }
  return true;
};
// 图片上传中
const afterRead = (file: any) => {
  uploadimg(file);
};

// 上传图片传给接口
function uploadimg(file: any) {
  const formData = new FormData();
  const loadingInstance = ElLoading.service({ text: "文件上传中..." });
  formData.append("files", file.file);
  axios
    .post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formData, {
      headers: {
        //头部参数
        "Content-Type": "multipart/form-data",
        // header('Access-Control-Allow-Origin:*')
      },
    })
    .then(function (res: any) {
      //请求成功
      loadingInstance.close();
      if (res.status == 200) {
        ElMessage.success("图片上传成功");
        let imagesUrl =
          "http://" +
          actionUrl.value +
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/";
        let datas:any = [
          { id: res.data, url: imagesUrl + res.data, isImage: true },
        ];
        reject_data.fileList = reject_data.fileList.concat(datas);
        reject_data.attachmentId.push(res.data);
      } else {
        ElMessage.success("图片上传失败!");
      }
    });
}
// 执行撤回方法
async function executewithdrawRejectInspection(item: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/withdrawRejectInspection",
    {
      orderid: item.orderid,
      id: item.id,
      orderdetailid:handleRowClickdata.value.detailid
    }
  );
  if (res.status == 200) {
    ElMessage.success("撤回成功");
    queryRejectInspectionList();
  } else {
    ElMessage.error(res.info);
  }
}
// 撤回驳回数据
async function withdrawRejectInspection(item: any) {
  ElMessageBox.confirm("确定要撤回吗？", "温馨提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  })
    .then(() => {
      executewithdrawRejectInspection(item);
    })
    .catch(() => {});
}
// 查询驳回记录
async function queryRejectInspectionList() {
  ReasonforrejectionList.value = [];
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/queryRejectInspectionList",
    { orderid: handleRowClickdata.value.id ,orderdetailid: handleRowClickdata.value.detailid }
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      let imagesUrl =
        "http://" +
        actionUrl.value +
        "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/";
      res.data.forEach((item: any) => {
        item.fileList = [];
        if (item.attachmentId) {
          item.attachmentId = item.attachmentId.split(",");
          item.attachmentId.forEach((item2) => {
            item.fileList.push({
              id: item2,
              url: imagesUrl + item2,
              isImage: true,
            });
          });
        } else {
          item.fileList = [];
        }
      });
    }
    ReasonforrejectionList.value = res.data;
  } else {
    ElMessage.error(res.info);
  }
}
// 删除质检记录
async function detectrecord(id: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/typeIn/withdraw",
    [id]
  );
  if (!res) {
    ElMessage.success("删除成功");
    queryBgmxByOrderidList.value.forEach((item: any, index: any) => {
      if (id == item.id) {
        queryBgmxByOrderidList.value.splice(index, 1);
      }
    });
  } else {
    ElMessage.error(res.info);
  }
}
//执行驳回操作
async function rejectInspectionApplication(datas: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/rejectInspectionApplication",
    datas
  );
  if (res.status == 200) {
    reject_change(1);
    ElMessage.success("驳回成功！");
    setTimeout(() => {
      loadData(1);
    }, 500);
  } else {
    ElMessage.error(res.info);
  }
}
// 驳回弹窗  取消 确定
async function reject_change(e: any) {
  if (e == 1) {
    reject.value = false;
    reject_data.attachmentId = [];
    reject_data.fileList = [];
    reject_data.rejectReason = "";
    fileList.value = [];
  } else {
    let attachmentId: any[] = [];
    reject_data.fileList.forEach((item: any) => {
      attachmentId.push(item.id);
    });
    let datas: any[] = [reject_data];
    if (reject_data.rejectReason == "") {
      ElMessage.error("请填写备注！");
      return;
    }
    datas[0].attachmentId = attachmentId.join(",");
    datas[0].orderdetailid= handleRowClickdata.value.detailid
    ElMessageBox.confirm("确定要驳回吗？", "温馨提示", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    })
      .then(() => {
        rejectInspectionApplication(datas);
      })
      .catch(() => {});
  }
}
// 实物检查弹窗 取消 确定
async function physicalInspection_change(e: any) {
  if (e == 1) {
    physicalInspection.value = false;
    checkRemark.value = "";
  } else {
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/Material/physicalInspection",
      {
        detailid: handleRowClickdata.value.detailid,
        id: handleRowClickdata.value.id,
        checkRemark: reject_data.rejectReason,
      }
    );
    if (res.status == 200) {
      reject_change(1);
      ElMessage.success("操作成功！");
      setTimeout(() => {
        loadData(1);
      }, 500);
    } else {
      ElMessage.error(res.info);
    }
  }
}
// 质检完工
async function completed(row: any) {
  let res = await $put(
    "/api/dgmompt/dgmomgl/v1.0/plandispatch_frm",
     {
                    "dataChange": [
                        {
                            "ChangeType": "Modify",
                            "ChangeInfo": {
                                "DataId": row.detailid,//派工单详情ID
                                "qcTaskStatus": "2"//写死
                            }
                        }
                    ]
                }
    // [
    //   {
    //     id: row.id,
    //     qcTaskStatus: 2,
    //   },
    // ]
  );
  if (res) {
    ElMessage.success("操作成功!");
    listData.value.forEach((item: any, index: any) => {
      if (row.id == item.id) {
        item.qcTaskStatus = 2;
      }
    });
  } 
}
// 实物检查撤回方法
async function withdrawPhysicalInspection(item: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/Material/withdrawPhysicalInspection",
    {
      id: item.id,
      detailid: item.detailid,
    }
  );
  if (res.status == 200) {
    ElMessage.success("撤回成功");
    loadData(1);
  } else {
    ElMessage.error(res.info);
  }
}
// 执行完成检查接口
async function Missionaccomplished(row: any) {
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/taskFinish", {
    id: row.id,
     detailid:row.detailid
    // qcTaskStatus:row.qcTaskStatus
  });
  if (res.status == 200) {
    ElMessage.success("操作成功");
    listData.value.forEach((item: any, index: any) => {
      if (row.id == item.id) {
        item.qcTaskStatus = 2;
      }
    });
  } else {
    ElMessage.error(res.info);
  }
}
// 1质检表单 2检查完工 3质检记录 4实物检查 5撤回 6驳回记录 7完成检查
function item_change(row: any, num: any) {
  handleRowClickdata.value = row;
  // 如果是实物检查 完成检查
  if(num==4||num==7){
       if(row.physicalcheckuser){
          // 判断是班组长或者是作业长 0不是  1是
          if(employeenamedata.value.momisteamleader!=1&&employeenamedata.value.momisforman!=1){
            // 判断当前登录人跟数据检查人是否一致
            if(row.physicalcheckuser!=employeenamedata.value.name_chs){
              ElMessage.error("当前数据只有检查人【"+row.physicalcheckuser+"】才可以操作");return
            }
          }
        }
  }
  if (num == 1) {
    goTask(row, 1);
  } else if (num == 2) {
    completed(row);
  } else if (num == 3) {
    goTask(row, 2);
    router.push({
      name: "Form_record201",
      state: { params: JSON.stringify(row) },
    });
 
  } else if (num == 4) {
    reject.value = true;
    (reject_data.attachmentId = []),
      (reject_data.orderid = handleRowClickdata.value.id),
      (reject_data.processinfo = handleRowClickdata.value.processinfo),
      (reject_data.rejectReason = ""),
      (reject_data.fileList = []),
      (reject_data.inspectionTime = handleRowClickdata.value.inspectionTime);
  } else if (num == 5) {
    if (row.qcTaskStatus == 0) {
      ElMessage.error("当前数据状态为【未检查】，无法操作撤回！");return
    }
    ElMessageBox.confirm("确定要撤回吗？", "温馨提示", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    })
      .then(() => {
        withdrawPhysicalInspection(row);
      })
      .catch(() => {});
  } else if (num == 6) {
    Reasonforrejection.value = true;
    queryRejectInspectionList();
  } else {
    ElMessageBox.confirm("确定要将当前完成检查检査吗？", "温馨提示", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    })
      .then(() => {
        if (row.qcTaskStatus == 1) {
          item_change(row, 2);
        } else {
          Missionaccomplished(row);
        }
      })
      .catch(() => {});
  }
}
// 参数封装方法 焊缝明细参数
function axiosdata(e: any) {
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
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let datas: any = {
    searchType: 3,
    physicalcheckuser: search.value.physicalcheckuser,
    qcTaskStatus: search.value.qcTaskStatus,
    jobnumber: search.value.jobnumber, //工号
    partsdrawingnumber: search.value.partsdrawingnumber, //部件图号
    componentdrawingnumber: search.value.componentdrawingnumber, //零件图号
    processname: search.value.processname, //工序名称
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


let JobnumberList = ref<listType[]>([]); //工号下拉数据
let queryDrawingnumberByJobnumberList = ref<listType[]>([]); //部件图号下拉数据
let queryComponentList = ref<listType[]>([]); //零件图号下拉数据
const selectblur1 = ref();
const selectblur = ref();
const selectblur2 = ref();
let Reasonforrejection = ref(false); //驳回记录弹窗
let physicalInspection = ref(false); //实物检查弹窗
let checkRemark = ref(""); //实物检查备注
let reject = ref(false); //驳回弹窗
let reject_data = reactive({
  inspectionTime: "", //报检次数
  rejectReason: "", //驳回原因
  attachmentId: [], //文件id
  fileList: [],
  orderid: "",
  processinfo: "",
  inspectionRemark:''
}); //驳回弹窗列表
let handleRowClickdata = ref();
// 查询
let search = ref<any>({
  jobnumber: "", //工号
  physicalcheckuser: "", //检查人
  partsdrawingnumber: "", //部件图号
  componentdrawingnumber: "", //零件图号
  qcTaskStatus: "0", //状态 任务状态(任务状态-0:待质检,1:质检中,2:已完检
  processname: "", //工序名称
});
interface listType {
  [x: string]: any;
}
// 报工记录数据
let queryBgmxByOrderidList = ref<listType[]>([]);
let ReasonforrejectionList = ref<listType[]>([]);
// 主列表数据
let listData = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "状态:",
    prop: "qcTaskStatus",
    format: (val: string) => {
      if (val == "0" || val == null) {
        return "未检查";
      } else if (val == "1") {
        return "待出报告";
      } else if (val == "2") {
        return "完成检查";
      }
    },
  },
  {
    label: "是否跳序:",
    prop: "momby5",
    format: (val: string) => {
      if (val == "0" || val == null) {
        return "否";
      } else if (val == "1") {
        return "是";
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
  // {
  //   label: "材质:",
  //   prop: "mrl",
  // },
  // {
  //   label: "规格:",
  //   prop: "mrl",
  // },
  // {
  //   label: "长度:",
  //   prop: "len",
  // },
  // {
  //   label: "合计工时:",
  //   prop: "hjgs",
  // },
  // {
  //   label: "报工工时:",
  //   prop: "bggs",
  // },
  {
    label: "执行班组:",
    prop: "executiveteam",
  },
  {
    label: "报检次数:",
    prop: "inspectionTime",
  },

  {
    label: "报检时间:",
    span: "2",
    prop: "inspectiondate",
  },
  {
    label: "报检人:",
    prop: "momby2",
  },
  {
    label: "报检人电话:",
    prop: "mobilephone",
  },

  {
    label: "检查时间:",
    prop: "physicalchecktime",
  },
  {
    label: "检査人员:",
    prop: "physicalcheckuser",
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
// 点击卡片
function goTask(obj: any, type: any) {
   window.sessionStorage.setItem("searchdata", JSON.stringify(search.value));
  if (type == 1) {
    router.push({
      name: "Qualityinspection_execution201",
      state: { params: JSON.stringify(obj) },
    });
  }
}
</script>

<style scoped>
.physicalInspection > div {
  padding-bottom: 10px;
}

.physicalInspection {
  text-align: left;
  font-size: 14px;
  padding: 10px;
  /* box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12); */
  border: 1px solid #d2d1d1;
  margin-bottom: 10px;
  border-radius: 5px;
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
