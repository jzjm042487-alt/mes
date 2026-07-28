<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto; background-color: #eff2f5; height: 100%">
            <div class="no-search">
                <div class="el-tab-pane fx-col">
                    <div class="header_box">
                        <div class="header_view">
                            <div style="display: flex; flex-wrap: wrap">
                                <div class="header_center" style="width: 100%;  align-items: center">
                                    问题分类<span style="color: red;padding: 0 5px;">*</span>
                                    <el-select v-model="routeQuery.momCategory" 
                                        style="width: 76%" placeholder="请选择">
                                        <el-option v-for="(item, index) in wtflList" :key="item.dictionaryTip" :label="item.dictionaryTip" :value="item.dictionaryTip"></el-option>
                                    </el-select>
                                </div>
                                <div class="header_center" style="width: 100%;  align-items: center">
                                    提问时间<span style="color: red;padding: 0 5px;">*</span>
                                     <el-date-picker style="width: 76%" disabled
                                        v-model="routeQuery.momQuestionTime"
                                        type="datetime"
                                        placeholder="请选择"
                                    />
                                </div>
                                <div class="header_center" style="width: 100%;  align-items: center">
                                    提问班组<span style="color: red;padding: 0 5px;">*</span>
                                    <el-select ref="selectblur" @change="changeTeam"  @visible-change="momallocationidVisible" filterable v-model="routeQuery.momTeamId" 
                                        style="width: 76%" placeholder="请选择">
                                        <el-option v-for="(item, index) in TeamList" :key="item.id" :label="item.momTeamName" :value="item.id"></el-option>
                                    </el-select>
                                </div>
                                <div class="header_center" style="width: 100%;  align-items: center">
                                    提问描述<span style="color: red;padding: 0 5px;">*</span>
                                    <el-input v-model="routeQuery.momDescription" maxlength="200" show-word-limit type="textarea" :rows="5" style="width: 76%"
                                        placeholder="请输入"></el-input>
                                </div>
                                <div class="header_center" style="width: 100%;  align-items: center">
                                    附件上传：
                                    <van-uploader v-if="fileList.length > 0" v-model="fileList" :max-count="1"
                                        :deletable="true" @delete="onDeleteFile" preview-size="5rem" />
                                    <van-uploader :after-read="afterRead" v-if="fileList.length < 3" :multiple="false"
                                        accept="image/*" :before-read="beforeRead" :max-count="1">
                                        <van-button icon="plus" size="mini" type="primary">上传</van-button>
                                    </van-uploader>
                                </div>
                            </div>
                        </div>
                    </div>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" class="btn-group">
                        <el-button type="" icon="Back" @click="buttom_click(1)" size="large"
                            style="width: 35%">取消</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large"
                            style="width: 35%">提交问题</el-button>
                    </el-row>
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed,onUnmounted } from "vue";
import utils from "@/utils/utils";
import axios from "axios";
import { $get, $post, $put, $del } from "@/utils/request";
import { ElMessage } from "element-plus";

onUnmounted(() => {
  if (timer) clearInterval(timer)
  timer = null
})
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        Object.assign(routeQuery.value, params);
    }
    get_wtflListdata(); //获取问题类型下拉数据
    getDefaultLoginPersonAndTeam(); //根据当前登录人
    actionUrl.value = location.host;
    startTimeTick();
    
});
let actionUrl = ref(""); //获取当前浏览器地址
// 表单数据
let routeQuery: any = ref({
    // id:'', //问题id
    momCategory: "", //问题类型
    momQuestionTime: "", //提问时间
    momTeamId: "", //提问班组
    momTeamName: "", //提问班组名称
    momDescription: "", //提问描述
}); //上一个页面的传参
let timer: number | null = null
const startTimeTick = () => {
  // 先立即赋值一次
  routeQuery.value.momQuestionTime = utils.getTime()
  // 定时器循环刷新
  timer = window.setInterval(() => {
    routeQuery.value.momQuestionTime = utils.getTime()
  }, 1000)
}
let wtflList: any = ref([]); //问题类型下拉数据
let TeamList: any = ref([]); //班组下拉数据
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any;
}
let fileList: any = ref([]); // 上传的图片列表
const selectblur = ref();
function momallocationidVisible(data: any) {
    if (!data) {
        selectblur.value.blur();
    }
}
// 提问班组改变时，获取班组班组名称
function changeTeam(data: any) {
    if (data) {
        routeQuery.value.momTeamName = TeamList.value.find((item: any) => item.id == data).momTeamName;
    }
}
// 根据当前登录人
   async function getDefaultLoginPersonAndTeam() {
      await $get("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryTeamData").then((res) => {
        //   console.log('根据当前登录人',res)
          if (res.status == 200) {
            TeamList.value = res.allTeams||[];
                routeQuery.value.momTeamId = res.userTeams.length>0?res.userTeams[0].id || "" : "";
                routeQuery.value.momTeamName = res.userTeams.length>0?res.userTeams[0].momTeamName || "" : "";
          }else{

          }
        });
    //   await $get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam").then((res) => {
    //       console.log('根据当前登录人',res)
    //       if (res.status == 200) {
    //             routeQuery.value.momTeamId = res.data[1][0].id;
    //             routeQuery.value.momTeamName = res.data[1][0].momteamname;
    //       }
    //     });
    }
// 获取问题类型下拉数据
 async function get_wtflListdata() {
   await $put("/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/79b90909-b200-4247-b679-2716f8ee1e70", {}).then((res) => {
            wtflList.value = res.returnValue ? res.returnValue.dgmomglhqyzdsjs : []
    });
}

// 图片上传前
const beforeRead = (file: any) => {
    // 允许的类型集合
    const allowTypes = ['image/jpeg', 'image/png'];
    if (!allowTypes.includes(file.type)) {
        ElMessage.error('仅支持上传 JPG、JPEG、PNG 格式图片');
        return false; // 阻止上传
    }
    return true; // 允许上传
};
// 图片上传中
const afterRead = (file: any) => {
    uploadimg(file);
};
// 上传图片
function uploadimg(file: any) {
    let loading = ElLoading.service({
        lock: true,
        text: '上传中...',
        background: 'rgba(0, 0, 0, 0.7)'
    });
    const formData = new FormData();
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
            loading.close();
            //请求成功
            // console.log('上传图片',res)
            if (res.data) {
                ElMessage.success("图片上传成功");
                let datas = [
                    {
                        id: res.data,
                        url:
                            "http://" +
                            actionUrl.value +
                            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
                            res.data,
                        isImage: true,
                    },
                ];
                fileList.value = fileList.value.concat(datas);
            }
        });
}
// 删除图片
function onDeleteFile(index: any) {
    fileList.value.splice(index, 1);
}





// 确定
async function buttom_click(e: any) {
    if (e == 1) {
        window.history.go(-1);
        return;
    }
   
    // 校验表单
    if (!routeQuery.value.momCategory) {
        ElMessage.error("请选择问题分类");
        return;
    }
    if (!routeQuery.value.momQuestionTime) {
        ElMessage.error("请选择提问时间");
        return;
    }
    if (!routeQuery.value.momTeamId) {
        ElMessage.error("请选择提问班组");
        return;
    }
    if (!routeQuery.value.momDescription) {
        ElMessage.error("请输入提问描述");
        return;
    }
    let datas = {
        ...routeQuery.value,
        attachmentIds: fileList.value.map((item: any) => item.id),
    }
   await $post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/saveData", datas).then((res) => {
    if (res.status == 200) {
        ElMessage.success("保存成功");
        window.history.go(-1);
    } else {
        ElMessage.error(res.data.info || "接口执行失败！");
    }
   });
}
</script>

<style scoped>
.custom-drawer .el-drawer__container {
    z-index: 1000;
    /* 设置一个足够高的值 */
}

.center_views>div {
    width: 48%;
    font-size: 14px;
    text-align: left;
    padding-left: 2%;
    padding-top: 10px;
}

.center_views {
    display: flex;
    flex-wrap: wrap;
    width: 96%;
    margin: auto;
    padding-bottom: 10px;
    background-color: white;
    border-radius: 5px;
    margin-top: 10px;
}

.userlist_name {
    color: #1989fa;
}

.userlist_center {
    font-size: 16px;
    padding-bottom: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
}

.drawer_header_view {
    position: absolute;
    z-index: 2;
    top: 0;
    left: 3%;
    width: 94%;
    height: 50px;
    background-color: white;
    display: flex;
    align-items: center;
    justify-content: space-between;
    font-size: 18px;
}

.center_view>div>div {
    padding-left: 10px;
}

.center_view>div:nth-child(1) {
    border-bottom: 1px solid #c3c0c0;
    /* padding-bottom: 10px; */
    padding-top: 0;
    width: 100%;
    padding-left: 6px;
    font-weight: 600;
    font-size: 18px;
}

.center_view>div {
    font-size: 16px;
    text-align: left;
    padding-top: 10px;
}

.center_view {
    padding-top: 10px;
    display: flex;
    flex-wrap: wrap;
    width: 96%;
    margin: auto;
    padding-bottom: 10px;
    background-color: white;
}

.qrcode_view {
    position: relative;
    width: 100%;
    background-color: white;
    padding: 10px 0;
    margin-top: 2px;
}

.header_center {
    width: 50%;
    font-size: 14px;
    text-align: left;
    padding-bottom: 20px;
    display: flex;
}

.header_viewtitle {
    text-align: left;
    font-size: 17px;
    font-weight: 600;
    width: 100%;
    padding-bottom: 10px;
    margin-bottom: 15px;
    border-bottom: 1px solid #d3d0d0;
}

.header_view {
    width: 94%;
    margin: auto;
}

.header_box {
    width: 100%;
    margin: auto;
    background-color: white;
    padding: 20px 0;
}

.btn-group {
    width: 100%;
    position: absolute;
    bottom: 0;
    left: 0;
    z-index: 2;
    padding-top: 10px;
    padding-bottom: 10px;
}

.mobileForm {
    position: relative;
    height: 100%;
    overflow: auto;
    background-color: #fff;
}

.header-search {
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
</style>
