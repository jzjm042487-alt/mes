<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <!-- 表单 -->
                    <div class="header_box">
                        <div class="header_view">
                            <div style="display: flex;flex-wrap: wrap;">
                                <div class="header_center">工号：{{ routeQuery.jobnumber || '-' }}</div>
                                <div class="header_center">部件图号：{{ routeQuery.partsdrawingnumber || '-' }}</div>
                                <div class="header_center">部件名称：{{ routeQuery.partsdrawingname || '-' }}</div>
                                <div class="header_center">零件图号：{{ routeQuery.componentdrawingnumber || '-' }}</div>
                                <div class="header_center">控制点：
                                     <!-- 0：H点   1：W点  9：无控制点 -->
                                    <span v-if="routeQuery.qcpointtype==0">H点</span>
                                    <span v-if="routeQuery.qcpointtype==1">W点</span>
                                    <span v-if="routeQuery.qcpointtype==9">无控制点</span>
                                </div>
                                <div class="header_center"><span>单件工时：</span>{{ routeQuery.djgs || '0' }}</div>
                                <div class="header_center"><span>准结工时：</span>{{ routeQuery.zjgs || '0' }}</div>
                                <div class="header_center"><span>总工时：</span>{{ routeQuery.hjgs || '0' }}</div>
                                <div class="header_center"><span>报工工时：</span>{{ routeQuery.bggs || '0' }}</div>
                                <div class="header_center"><span>剩余量：</span>{{ routeQuery.surplusnumber || '0' }}分钟
                                </div>
                                <div class="header_center"><span>工序名称：</span>{{ routeQuery.processname }}</div>
                                <div class="header_center"><span>工序序号：</span>{{ routeQuery.processserialnumber }}</div>
                                 <div class="header_center"><span>工种：</span>{{ routeQuery.momgz }}</div>
                                 
                                  <div class="header_center" style="width:100%;"><span>WPS：</span>
                                    <div style="width: 76%;">{{ routeQuery.momzcwjandhc || '-' }}</div>
                                </div>
                                <div class="header_center" style="width:100%;"><span>工序内容：</span>
                                    <div style="width: 76%;">{{ routeQuery.processcontent || '-' }}</div>
                                </div>
                                 <div class="header_center" style="width: 100%;align-items: center;">
                                    下料尺寸：
                                    <el-input size="default" clearable style="width: 75%;" v-model="blankSize"
                                        placeholder="下料尺寸">
                                    </el-input>
                                </div>
                                <div class="header_center"  style="width: 100%;align-items: center;">报工时间：
                                    <el-date-picker style="width: 76%;" v-model="qcReportingDate" clearable
                                        type="datetime" placeholder="报工时间" />
                                </div>
                                <div class="header_center" v-if="routeQuery.qcpointtype!=0&&routeQuery.qcpointtype!=1" style="width: 100%;align-items: center;">是否报检：
                                 <el-radio-group v-model="qcpointtype">
                                    <el-radio label="1" value="1" size="small">是</el-radio>
                                    <el-radio label="2" value="2" size="small">否</el-radio>
                                </el-radio-group>
                                </div>
                                <div class="header_center"  style="width: 100%;align-items: center;">本工序是否临改：
                                 <el-radio-group v-model="routeQuery.momby12">
                                    <el-radio label="1" value="1" size="small">是</el-radio>
                                    <el-radio label="0" value="0" size="small">否</el-radio>
                                </el-radio-group>
                                <el-button style="margin-left: 20px;" type="primary" size='small' @click="lingai_change">临改查看</el-button>
                                </div>
                                <div class="header_center" style="width: 100%;align-items: center;">协作人员：
                                    <el-select v-model="collaborateid" style="width: 75%;" multiple ref="selectblur"
                                        @change='collaborateList_change' @visible-change="momallocationidVisible"
                                        filterable clearable placeholder="请选择">
                                        <el-option v-for="item in TeamUserList" :key="item.id" :label="item.name"
                                            :value="item.id">
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="header_center" style="width: 100%;align-items: center;">班组人员：
                                    <el-select v-model="Reportinguserid" style="width: 75%;" multiple ref="selectblur2"
                                        @change='teamsList_change' filterable @visible-change="momallocationidVisible2"
                                        clearable placeholder="请选择">
                                        <el-option v-for="item in queryTeamUserList" :key="item.id" :label="item.name"
                                            :value="item.id">
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="header_center" style="width: 100%;align-items: center;">
                                    检验编号：
                                    <el-input size="default" clearable style="width: 75%;" v-model="inspectionNumber"
                                        placeholder="检验编号">
                                    </el-input>
                                </div>
                                <div class="header_center" style="width: 100%;align-items: center;">
                                    报工备注：
                                    <el-input size="default" clearable style="width: 75%;" v-model="remark"
                                        placeholder="备注(选填)">
                                    </el-input>
                                </div>
                                <div class="header_center" style="width: 100%;padding-bottom: 0;align-items: center;">
                                    上传图片：
                                    <div v-if="!attachmentId">
                                        <van-uploader :after-read="afterRead" :multiple="false"
                                             accept="image/*" :before-read="beforeRead" :max-count="1">
                                            <van-button icon="plus" size="small" type="primary">上传图片</van-button>
                                        </van-uploader>
                                    </div>
                                    <div v-else>
                                        <van-uploader v-model="fileList" :max-count="1" :deletable="false"
                                            preview-size="5rem" />
                                        <el-button type="primary" size='small' @click="del_images()">删除图片</el-button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div v-if="queryWeldingInfoList.length>0" style='text-align: left;padding:5px 10px;'>焊材信息</div> 
                    <el-table v-if="queryWeldingInfoList.length>0" :data="queryWeldingInfoList" :border="true" height="160px" header-row-class-name="table-title"
                        stripe>
                        <el-table-column align="center" label="最低预热温度" prop="maxyltemperature" resizable></el-table-column>
                        <el-table-column align="center" label="最高间层温度" prop="maxcjtemperature" resizable></el-table-column>
                        <el-table-column align="center" label="焊接方法" prop="weldingmethod" resizable></el-table-column>
                        <el-table-column align="center" label="填充金属类型" prop="weldingfillermetaltype" resizable></el-table-column>
                        <el-table-column align="center" label="填充金属种类" prop="fluxesfillermetaltype" resizable></el-table-column>
                        <el-table-column align="center" label="金属直径" prop="fillermetaldiameter" resizable></el-table-column>
                        <el-table-column align="center" label="电流" prop="maxcurrent" resizable></el-table-column>
                        <el-table-column align="center" label="电压" prop="maxvoltage" resizable></el-table-column>
                    </el-table>
                    <div class="fx"
                        style='text-align: left;padding:5px 10px;align-items: center;justify-content: space-between;'>
                        <span>本次报工</span>
                        <div class="fx">
                            <el-button type="primary" size='small' @click="Automatic_assign(1)">焊材申领</el-button>
                            <el-button type="primary" :disabled="ThisjobapplicationList.length == 0" size='small'
                                @click="Automatic_assign(2)">自动分配</el-button>
                        </div>
                    </div>
                    <el-table :data="ThisjobapplicationList" :border="true" height="200px"
                        header-row-class-name="table-title" stripe>
                        <el-table-column prop="momusername" align="center" label="姓名">
                        </el-table-column>
                        <el-table-column prop="momteamname" align="center" label="班组">
                        </el-table-column>
                        <el-table-column prop="account" align="center" label="工作占比%">
                        </el-table-column>
                        <el-table-column prop="momby10" width="120" align="center" label="工时分配(分钟)">
                            <template #default="{ row }">
                                <div @click="input_change(row)">
                                    <el-input @blur="momby10input" type="number" style="width: 100%"
                                        oninput="this.value = this.value.replace(/\\D/g,'')" v-model="row.momby10"
                                        placeholder="请输入" size="small"></el-input>
                                </div>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div style='text-align: left;padding:5px 10px;'>报工记录</div>
                    <el-table :data="material_detail" :border="true" height="160px" header-row-class-name="table-title"
                        stripe>
                        <el-table-column align="center" label="报工时间" prop="momendtime" resizable></el-table-column>
                        <el-table-column align="center" label="报工班组" prop="momteamname" resizable></el-table-column>
                        <el-table-column align="center" label="报工人" prop="momusername" resizable></el-table-column>
                        <el-table-column align="center" label="报工工时" prop="momby10" resizable>
                        </el-table-column>
                    </el-table>
                    <div style='height:100px'></div>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" class="btn-group">
                        <el-button type="primary" icon="Back" @click="buttom_click(1)" size="large"
                            style="width: 35%;">返回</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large"
                            style="width: 35%;">报工</el-button>
                    </el-row>
                </div>
            </div>
            <!-- 临改查看 -->
            <el-drawer
                v-model="lingaimodal"
                title="临改查看"
                :close-on-click-modal="true"
                :with-header="false"
                direction="btt"
                size="65%"
                >
                <template #default>
                    <div style="height: 90%; overflow: auto">
                    <div
                        v-if="lingaiList.length > 0"
                        class="center_views"
                        v-for="(item, index) in lingaiList"
                        :key="index"
                    >
                        <div style="width:100%">工序内容：{{ item.processContent }}</div>
                        <div style="width:100%">支持文件及焊材：{{ item.momzcwjandhc }}</div>
                        <div>工种：{{ item.momgz }}</div>
                        <div>工装图号：{{ item.momgzth }}</div>
                        <div>控制点：
                            <span v-if="item.qcPointtype==1">H点</span>
                            <span v-if="item.qcPointtype==2">W点</span>
                            <span v-if="item.qcPointtype==9">无控制点</span>
                        </div>
                        <div>临改人：{{ item.momcreateedit_createdby }}</div>
                         <div style="width:100%">临改时间：{{ item.createdon }}</div>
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
            <!-- wps确认 -->
            <el-drawer
                v-model="wpsqueren"
                title="WPS确认"
                :close-on-click-modal="false"
                :with-header="true"
                direction="btt"
                size="65%"
                >
                <template #default>
                    <div style="height: 90%; overflow: auto">
                           <div class="header_center" style="width: 100%;align-items: center;">生产WPS：
                                    <el-select v-model="momzcwjandhc" style="width: 75%;" ref="selectblur3" @visible-change="momallocationidVisible3" filterable
        remote reserve-keyword clearable placeholder="请选择" :remote-method="remotemethodchange">
                                        <el-option v-for="(item,index) in queryDataList" :key="index" :label="item.wpsnumber"
                                            :value="item.wpsnumber">
                                        </el-option>
                                    </el-select>
                            </div>
                             <!-- 底部按钮 -->
                    <el-row justify="space-around" class="btn-group">
                        <el-button type="primary" @click="wpsqueren=false" size="large"
                            style="width: 35%;">取消</el-button>
                        <el-button type="primary" @click="wps_save" size="large"
                            style="width: 35%;">确定</el-button>
                    </el-row>
                    </div>
                </template>
            </el-drawer>
        </main>
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import axios from 'axios';
import {  $post, $del } from "@/utils/request";
import { ElMessage } from 'element-plus';
import utils from '@/utils/utils'
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        params.momby12=params.momby12==null?'0':params.momby12
        Object.assign(routeQuery.value, params)
    }
    actionUrl.value = location.host
    qcReportingDate.value=utils.datachange('','')
    get_queryOtherTeamUserList(); //获取协作人员数据
    get_queryTeamUserList();  //获取班组下拉数据
    get_queryBgmxByOrderid();  //获取报工记录
    get_queryDispatchOrderByOrderid(); //获取详情
    get_queryWeldingInfo(); //获取焊材信息
})
let queryDataList:any=ref([]) //wps下拉数据
let momzcwjandhc=ref('') //生产wps
let wpsqueren=ref(false) //wps确认弹窗
let lingaimodal=ref(false) //临改查看弹窗
let lingaiList:any = ref([])  //临改列表
let blankSize=ref(''); //下料尺寸
let qcReportingDate=ref('')  //报工时间
const qcpointtype=ref('')  //是否报检
let inputindex = ref('')  //获取本次报工输入的index
let list1:any = ref([])
let list2:any = ref([])
let ThisjobapplicationList:any = ref([]) //本次报工列表
let queryWeldingInfoList:any = ref([])//焊材信息列表
let material_detail:any = ref([])  //报工记录列表
let collaborateid:any = ref([])// 协作人员选择的数据
let TeamUserList:any = ref([])
let Reportinguserid:any = ref([])// 报工班组选择人员的数据
let queryTeamUserList:any = ref([])
let remark = ref('')  //报工备注
let inspectionNumber = ref('')//检验编号
let attachmentId = ref('')  //上传图片后的id
let fileList:any = ref([]);  //文件上传
let actionUrl = ref('')  //获取当前浏览器地址
let routeQuery:any = ref({})//上一个页面的传参
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
// 下拉选择模板数据
const selectblur = ref()  //协作人员下拉框
const selectblur2 = ref()  //班组人员下拉框
const selectblur3 = ref()  //wps下拉框
function momallocationidVisible(data:any) {
    if (!data) {
        selectblur.value.blur();
    }
}
function momallocationidVisible2(data:any) {
    if (!data) {
        selectblur2.value.blur();
    }
}
function momallocationidVisible3(data:any) {
    if (!data) {
        selectblur3.value.blur();
    }
}
// 点击临改
async function lingai_change() {
     let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderChangeList",{dispatchingOrderId:routeQuery.value.id},true);
     if (res.status == 200) {
        lingaimodal.value=true
        res.data.forEach((item:any) => {
            item.createdon=utils.datachange(item.createdon,'')
        });
         lingaiList.value = res.data || [];
     } else {
         lingaiList.value = [];
         ElMessage.error(res.info);
     }
} 
// 查询焊材信息  routeQuery.value.momzcwjandhc 'ESW-Fe4-01035'
async function get_queryWeldingInfo() {
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/wps/queryWeldingInfo",{wpsnumber:routeQuery.value.momzcwjandhc},false);
  if (res.status == 200) {
    queryWeldingInfoList.value = res.data || [];
  } else {
    queryWeldingInfoList.value = [];
    ElMessage.error(res.info);
  }
}
// 查询详情数据
async function get_queryDispatchOrderByOrderid() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderByOrderid', {
         id: routeQuery.value.id ,
         detailid: routeQuery.value.detailid 
        })
    if (res.status == 200) {
        if (res.data) {
            routeQuery.value.surplusnumber = res.data.basetotalmanhour
            remark.value = res.data.remark || ''
            attachmentId.value = res.data.attachmentId || ''
            let datas = [{ id: attachmentId.value, url: 'http://' + actionUrl.value + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + attachmentId.value, isImage: true }]
            fileList.value = datas
        }
    } else {
        ElMessage.error(res.info);
    }
}
// 将工时平均分给用户
function distributePoints(totalPoints:any, numPeople:any) {
    const basePoints = Math.floor(totalPoints / numPeople); // 每个人分到的基础分数
    const remainingPoints = totalPoints % numPeople; // 剩余的分数
    // 创建一个数组，分配基础分数
    const points = Array(numPeople).fill(basePoints);
    // 将剩余的分数分给第一个人
    points[0] += remainingPoints;
    return points;
}
// 根据根据派工单id查询焊材信息
async function queryWeldInfoByOrderid() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryWeldInfoByOrderid', {
        id: routeQuery.value.id,
        weldingMethod: routeQuery.value.weldingMethod
    })
    if (res.status == 200) {
        if (res.data) {
            //    // 工号：jobNo  部件图号：partNo  派工单ID：taskId   焊接方法:method 库区ID:momwarehouseid 焊材牌号:weldname  焊缝ID:weldSeamID
            let datas = '?jobNo=' + res.data.jobnumber + '&partNo=' + res.data.partsdrawingnumber +
                '&taskId=' + res.data.id + '&method=' + res.data.weldingMethod + '&wareHouseList=' +
                 encodeURIComponent(JSON.stringify(res.data.wareHouseList)) + '&weldname=' + 
                 res.data.weldname + '&weldSeamID=' + res.data.weldSeamID+'&momzcwjandhc='+
                 momzcwjandhc.value+'&momWps='+momzcwjandhc.value+'&momProcessNo='+
                 routeQuery.value.processserialnumber+'&momProcessContent='+routeQuery.value.processcontent+
                 '&momWeldNumber='+routeQuery.value.weldNo

            window.location.assign('/lxd/mobile/inner/index.html#/shenlingtask' + datas);
        }
    } else {
        ElMessage.error(res.info);
    }
}
// 选择wps后确认
function wps_save(){
    if(!momzcwjandhc.value){
        ElMessage.error('请选择生产wps');return
    }
queryWeldInfoByOrderid()
}
function remotemethodchange(e){
    if(e){
        getqueryDataList(e,false)
    }
}
// 获取wps下拉数据
 async function getqueryDataList(wpsnumber,show){
      let res = await $post("/api/dgmompt/dgmomgl/v1.0/wps/queryDataList",{
        startpage:1,
        limitlength:50,
        wpsnumber:wpsnumber||''
      },show);
      if(res.status==200){
        queryDataList.value=res.data||[]
      }else{
        queryDataList.value=[]
        ElMessage.error('获取wps下拉数据失败'+res.status);
      }
}
// 1焊材申领  2自动分配
function Automatic_assign(e: any) {
    if (e == 1) {
        momzcwjandhc.value=''
        wpsqueren.value=true;
        setTimeout(() => {
             getqueryDataList(routeQuery.value.momzcwjandhc||'',true)
        }, 100);
        return
        queryWeldInfoByOrderid()
    } else {
        if (!routeQuery.value.surplusnumber) {
            ThisjobapplicationList.value.forEach((item: any, index: any) => {
                item.momby10 = 0
            })
            // ElMessage.error('暂无可分配工时！');
            return
        }
        let distribution = distributePoints(routeQuery.value.surplusnumber, ThisjobapplicationList.value.length);
        ThisjobapplicationList.value.forEach((item: any, index: any) => {
            item.momby10 = distribution[index]
        })
        Calculatetheproportion(1)
    }
}
// 获取本次报工输入当前行的下标
function input_change(row: any) {
    ThisjobapplicationList.value.forEach((item: any, index: any) => {
        if (row.momEmployeeId == item.momEmployeeId) {
            inputindex.value = index
        }
    })

}
// 计算占比
function Calculatetheproportion(e: any) {
    if (routeQuery.value.surplusnumber) {
        let total = 0
        ThisjobapplicationList.value.forEach((item: any) => {
            item.account = Number(item.momby10) / Number(routeQuery.value.surplusnumber)
            item.account = item.account * 100
            item.account = item.account.toFixed(2)
            total += Number(item.account)
        })
        let nums = 100 - Number(total)
        if (e == 1) {
            ThisjobapplicationList.value[0].account = (Number(ThisjobapplicationList.value[0].account) + nums).toFixed(2)
        } else {
            if (nums > 0) {
                // this.ThisjobapplicationList[0].account=(Number(this.ThisjobapplicationList[0].account)+nums).toFixed(2)
            }
        }
    }
}
// 工时输入
function momby10input(e:any) {
    if (!ThisjobapplicationList.value[inputindex.value].momby10) { return }
    let num = 0
    ThisjobapplicationList.value.forEach((item: any) => {
        num += Number(item.momby10)
    })
    if (num > Number(routeQuery.value.surplusnumber)) {
        ThisjobapplicationList.value[inputindex.value].momby10 = ''
        ThisjobapplicationList.value[inputindex.value].account = '0.00'
        ElMessage.error('本次报工列表所有工时之和大于剩余量，请重新输入！');
    }
    ThisjobapplicationList.value.forEach((item: any) => {
        if (item.momby10 > 0) {
            item.account = (Number(item.momby10) / Number(num) * 100).toFixed(2)
        } else {
            item.momby10 = 0
            item.account = '0.00'
        }
    })

}
// 协作人员选择
function collaborateList_change(id:any) {
    for (let index = 0; index < collaborateid.value.length; index++) {
        let item = collaborateid.value[index];
        for (let index2 = 0; index2 < Reportinguserid.value.length; index2++) {
            let items = Reportinguserid.value[index2];
            if (item == items) {
                ElMessage.error('不能重复选择');
                collaborateid.value.splice(index, 1)
            }
        }
    }
    let collaborateidarr:any[] = []
    collaborateid.value.forEach((item1: any) => {
        TeamUserList.value.forEach((item: any) => {
            if (item1 == item.id) {
                collaborateidarr.push({
                    momusername: item.name_chs,
                    momteamname: item.momteamname,
                    account: '0.00',
                    momby10: '',
                    momteamgroup: item.momteamid,
                    momEmployeeId: item.userid
                })
            }
        })
    })
    list1.value = collaborateidarr
    ThisjobapplicationList.value = list1.value.concat(list2.value)
    Automatic_assign(2)
}
// 班组人员选择 
function teamsList_change(id:any) {
    for (let index = 0; index < collaborateid.value.length; index++) {
        let item = collaborateid.value[index];
        for (let index2 = 0; index2 < Reportinguserid.value.length; index2++) {
            let items = Reportinguserid.value[index2];
            if (item == items) {
               
                ElMessage.error('不能重复选择');
                Reportinguserid.value.splice(index2, 1)
            }
        }
    }

    let Reportinguseridarr:any[] = []
    Reportinguserid.value.forEach((item1: any) => {
        queryTeamUserList.value.forEach((item: any) => {
            if (item1 == item.id) {
                Reportinguseridarr.push({
                    momusername: item.name_chs,
                    momteamname: item.momteamname,
                    account: '0.00',
                    momby10: '',
                    momteamgroup: item.momteamid,
                    momEmployeeId: item.userid
                })
            }
        })
    })
    list2.value = Reportinguseridarr
    ThisjobapplicationList.value = list1.value.concat(list2.value)
    Automatic_assign(2)
}
// 获取班组人员数据
async function get_queryTeamUserList() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryTeamUserList', {})
    if (res.status == 200) {
        if (res.data && res.data.length > 0) {
            res.data.forEach((item: any) => {
                item.name = item.name_chs + '-' + item.momteamname
            })
        }
        queryTeamUserList.value = res.data || []
    } else {
        ElMessage.error(res.info);
    }
}
// 获取协作人员数据
async function get_queryOtherTeamUserList() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryOtherTeamUserList', {})
    if (res.status == 200) {
        if (res.data && res.data.length > 0) {
            res.data.forEach((item: any) => {
                item.name = item.name_chs + '-' + item.momteamname
            })
        }
        TeamUserList.value = res.data || []
    } else {
        ElMessage.error(res.info);
    }
}
// 获取报工记录数据
async function get_queryBgmxByOrderid() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryBgmxByOrderid', { id: routeQuery.value.id })
    // console.log('获取报工记录',res)
    if (res.status == 200) {
        if (res.data && res.data.length > 0) {
            let totalnum = 0
            res.data.forEach((item: any) => {
                item.isupdate = false
                item.hjgs = item.momby10.split(":")
                item.totalnum = Number(item.hjgs[0]) * 60
                item.totalnum = item.totalnum + Number(item.hjgs[1])
                totalnum += Number(item.totalnum)
            })
            if (routeQuery.value.surplusnumber) {
                routeQuery.value.surplusnumber = Number(routeQuery.value.basetotalmanhour) - Number(totalnum)
            }
        }
        material_detail.value = res.data || []
    } else {
        ElMessage.error(res.info);
    }
}
// 图片上传前
const beforeRead = (file:any) => {
    //   if (file.type !== 'image/jpeg') {
    //     ElMessage.error('请上传 jpg 格式图片');return
    //     return false;
    //   }
    return true;
};
// 图片上传中
const afterRead = (file:any) => {
    uploadimg(file)
};
// 删除图片
async function del_images() {
    let res = await $del('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + attachmentId.value)
    if (res) {
        attachmentId.value = ''
    } else {
        ElMessage.success('图片删除失败!');
    }
}
// 上传图片传给接口
function uploadimg(file:any) {
    const formData = new FormData()
    const loadingInstance = ElLoading.service({ text: '文件上传中...' })
    formData.append('files', file.file)
    axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData,
        {
            headers: { //头部参数
                'Content-Type': 'multipart/form-data'
                // header('Access-Control-Allow-Origin:*')
            }
        }).then(function (res) { //请求成功
            loadingInstance.close();
            if (res.status == 200) {
                ElMessage.success('图片上传成功');
                let datas = [{ id: res.data, url: 'http://' + actionUrl.value + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + res.data, isImage: true }]
                fileList.value = datas
                attachmentId.value = res.data
            } else {
                ElMessage.success('图片上传失败!');
            }
        })
}
// 确定
async function buttom_click(e: any) {
    if (e == 1) {
        window.history.go(-1); return
    } else {
        if(routeQuery.value.qcpointtype!=0&&routeQuery.value.qcpointtype!=1){
            if (!qcpointtype.value) {
                ElMessage.error('请选择是否报检！'); return
            }
        }
         if(String(routeQuery.value.processcontent ?? '').includes('下料')&&String(routeQuery.value.momgz ?? '').includes('划线工')){
             if (!inspectionNumber.value) {
                ElMessage.error('请输入检验编号'); return
              }
              if (blankSize.value) {
                ElMessage.error('请输入下料尺寸'); return
              }
        }
          if (!qcReportingDate.value) {
            ElMessage.error('请选择报工时间！'); return
        }
        if (ThisjobapplicationList.value.length == 0) {
            ElMessage.error('请选择报工人员！'); return
        }
        for (let index = 0; index < ThisjobapplicationList.value.length; index++) {
            // if (ThisjobapplicationList.value[index].momby10 == "") {
            //     ElMessage.error('请输入第' + (index + 1) + '行的报工工时'); return
            // }
        }
        let datas :any= {
            momby12: routeQuery.value.momby12,
            blankSize:blankSize.value, //下料尺寸
            isInspection:qcpointtype.value == "1" ? "1" : "0", //是否报检
            qcpointtype:qcpointtype.value=='1'?'3':routeQuery.value.qcpointtype,  //是否报检
            reporttime: utils.datachange(qcReportingDate.value,''),  //报工时间
            attachmentId: attachmentId.value,
            remark: remark.value,
            inspectionNumber: inspectionNumber.value,
            id: routeQuery.value.id, //派工单ID
            finishednum: routeQuery.value.qty,
            partorderplanid: routeQuery.value.partorderplanid,
            batchComponentorderId: routeQuery.value.batchComponentorderId,
            processserialnumber: routeQuery.value.processserialnumber,
            basetotalmanhour: routeQuery.value.basetotalmanhour,  //总分钟数
            begindate: routeQuery.value.begindate,
            enddate: routeQuery.value.enddate,
            reportingteam: routeQuery.value.reportingteam,
            reportDetailList: []
        }
        ThisjobapplicationList.value.forEach((item: any) => {
            datas.reportDetailList.push({
                'momteamgroup': item.momteamgroup,  //班组ID
                'momEmployeeId': item.momEmployeeId,  //用户ID
                'momby10': item.momby10,  //工时
                'username': item.momusername
            })
        })
         // /api/dgmompt/dgmomgl/v1.0/Material/addOrderReport 单个
        // api/dgmompt/dgmomgl/v1.0/Material/addBatchOrderReport 批量
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/addBatchOrderReport', [datas])
        if (res.status == 200) {
            ElMessage.success('报工成功!');
            window.history.go(-1); return
        } else {
            ElMessage.error(res.info);
        }
    }
}
</script>

<style scoped>
.custom-drawer .el-drawer__container {
    z-index: 1000;
    /* 设置一个足够高的值 */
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

.header_center {
    width: 50%;
    font-size: 14px;
    text-align: left;
    padding-bottom: 10px;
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


.header-search {
    padding-bottom: 10px;
}
</style>