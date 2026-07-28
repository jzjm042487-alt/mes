<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <div v-if="Signature == true">
                        <SignatureBoard @bindCloseFlag="bindCloseFlag" @seaveImages="seaveImages"></SignatureBoard>
                    </div>
                    <!-- 表单 -->
                    <div class="header_box">
                        <div class="header_view">
                            <div style="display: flex;flex-wrap: wrap;">
                                <div class="header_center">工号：{{ routeQuery.jobNumber || '-' }}</div>
                                <div class="header_center">部件图号：{{ routeQuery.partDrawingNumber || '-' }}</div>
                                <div class="header_center">
                                    零件图号：{{ routeQuery.componentDrawingNumber || '-' }}</div>
                                <div class="header_center">质检点位：<div style="width:60%">
                                        {{ routeQuery.qcPointTypeName || '-' }}</div>
                                </div>
                                <div class="header_center">热处理炉次：{{ routeQuery.htFurnaceNumber || '-' }}</div>
                                <div class="header_center">热处理典卡：{{ routeQuery.htPointCard || '-' }}
                                </div>
                                <div class="header_center">批次号：{{ routeQuery.assemblyBatchNo || '-' }}</div>
                                <div class="header_center">检验标准：{{ routeQuery.qcStandardName || '-' }}</div>
                                <div class="header_center" style="width: 100%;">
                                    工序名称：{{ routeQuery.processName || '-' }}</div>
                                <div class="header_center"
                                    style="width: 100%;display: flex;align-items: center;justify-content: space-between;">
                                    <div> 表单名称：{{ routeQuery.qcFormTemplateName || '-' }}</div>
                                    <el-button type="primary" size="small" v-if="routeQuery.htFurnaceNumber" @click="Screennumber">屏号查看</el-button>
                                </div>
                                <div class="header_center" v-if="routeQuery.taskStatus < '3'"
                                    style="width: 100%;align-items: center;">信息模板：
                                    <el-select v-model="Templateid" :disabled="routeQuery.taskStatus >= '3'"
                                        style="width: 76%;" @change="Template_click" clearable placeholder="请选择">
                                        <el-option v-for="item in Templatedata" :key="item.id" :label="item.name"
                                            :value="item.id">
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="header_center" style="width: 100%;align-items: center;">报工时间：
                                    <el-date-picker style="width: 76%;" disabled v-model="qcReportingDate" clearable
                                        type="datetime" placeholder="报工时间" />
                                </div>

                                <div class="header_center" style="width: 100%;align-items: center;">
                                    检验结果：
                                    <el-select v-model="resulthg" disabled style="width: 76%;" placeholder="请选择">
                                        <el-option label="合格" value="0"></el-option>
                                        <el-option label="不合格" value="1"></el-option>
                                        <!-- <el-option label="未检" value="2"></el-option> -->
                                    </el-select>
                                </div>
                                <div  v-if="signatureList.length>0" style="width: 100%;font-size: 15px;" v-for="(item,index) in signatureList" :key="index">
                                   <div style="display: flex;align-items: center;">
                                        <span> 检查人：{{ item.momCreateEdit.createdBy }}</span>
                                        <img v-if="item.qcAttachment" :src="item.qcAttachment" style="width:50%;height: 60px" alt="签名图片">
                                   </div>
                                    <div style="text-align: left;">检查时间：{{ item.checkTime ||'-'}}</div>
                                </div>
                            </div>
                        </div>
                        <div v-if="routeQuery.taskStatus < '3'" style="padding-top: 10px;"></div>
                        <div class="fx" v-if="routeQuery.taskStatus < '3'"
                            style="align-items: center;justify-content: space-between;width: 96%;margin: auto">
                            <div style="font-size: 16px">批量报工</div>
                            <el-button type="primary" @click="Batchnumber_change">选择批量报工</el-button>
                        </div>
                        <div class="header_center" v-if="checkedassemblyBatchNoList.length > 0"
                            style="width: 96%;margin: auto;padding-bottom: 0;padding-top: 10px;">
                            <div><span v-for="(item, index) in checkedassemblyBatchNoList" :key="index">{{ item }}<span
                                        v-if="index != checkedassemblyBatchNoList.length - 1">，</span></span></div>
                        </div>
                    </div>
                    <div style="padding-top: 10px;"></div>
                    <div style=" height: 50vh; overflow: auto;padding-bottom:80px " v-if="routeQuery.taskStatus < 3">
                        <div class="center_view" v-for="(item0, index0) in qcItemVoList" :key="index0">
                            <div style="padding-bottom: 10px;display: flex;justify-content: space-between;"
                                @click="qcItemVoListclick(index0)">
                                <div style="padding-left: 0;"><span>{{ index0 + 1 }}</span> <span>{{ item0.groupName
                                        }}</span> </div>
                                <div style="padding-right: 10px;" v-if="qcItemVoListindex == index0"><el-icon>
                                        <ArrowUp />
                                    </el-icon></div>
                                <div style="padding-right: 10px;" v-else><el-icon>
                                        <ArrowDown />
                                    </el-icon></div>
                            </div>
                            <div v-for="(item, index) in item0.qcItems" v-if="qcItemVoListindex == index0" :key="index"
                                style="width: 100%;">
                                <div style="width: 100%;font-weight: 600;"><span>{{ Number(index) + 1 }}</span> {{ item.name }}
                                </div>
                                <!-- 文本输入框 -->
                                <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                                    v-for="(items, indexs) in item.resultSetsNum">
                                    <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：</div>
                                    <el-input size="" type="text" :key="index" v-model="items.value"
                                        placeholder="请输入"></el-input>
                                </div>
                                <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                                    v-for="(items, indexs) in item.resultSetsNum">
                                    <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：</div>
                                    <el-input size="" type="text" :key="index" v-model="items.value"
                                        placeholder="请输入"></el-input>
                                </div>
                                <!-- 数字输入框 没有小数点 -->
                                <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                                    v-for="(items, indexs) in item.resultSetsNum">
                                    <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：</div>
                                    <el-input size="" type="text" :key="index"
                                        oninput="value=value.replace(/[^0-9]/g,'')" v-model="items.value"
                                        placeholder="请输入"></el-input>
                                </div>
                                <!-- 数字输入框 有小数点 -->
                                <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                                    v-for="(items, indexs) in item.resultSetsNum">
                                    <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：</div>
                                    <el-input size="" type="text" :key="index" v-model="items.value"
                                        placeholder="请输入"></el-input>
                                </div>
                                <!-- 单选按钮 -->
                                <div style="width: 100%;" v-if="item.moduleType == 3 && item.itemValue.length > 0">
                                    <div style="padding: 0 10px;">
                                        <el-radio v-model="item.defaultValue" size="small" :label="items"
                                            v-for="(items, indexs) in item.itemValue" :key="indexs"></el-radio>
                                    </div>
                                </div>
                                <!-- 多选按钮 -->
                                <div style="width: 100%;" v-if="item.moduleType == 4 && item.itemValue.length > 0">
                                    <div style="padding: 0 10px;">
                                        <el-checkbox-group v-model="item.defaultValue">
                                            <el-checkbox v-for="(item2, index2) in item.itemValue" :key="index2"
                                                :label="item2"></el-checkbox>
                                        </el-checkbox-group>
                                    </div>
                                </div>
                                <!-- 文件上传 -->
                                <div v-if="item.moduleType == 5" @click="getindex(index)">
                                    <div v-if="item.defaultValue.length < 1">
                                        <van-uploader :after-read="afterRead" :multiple="false"
                 accept="image/*" :before-read="beforeRead" :max-count="1">
                                            <van-button icon="plus" size="mini" type="primary">上传文件</van-button>
                                        </van-uploader>
                                    </div>
                                    <div v-else>
                                        <van-uploader v-model="item0.fileList" :max-count="1" :deletable="false"
                                            preview-size="5rem" />
                                        <el-button type="primary" @click="del_images">删除图片</el-button>

                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div v-else style="height:50vh;overflow:auto;">
                        <div class="center_views" v-for="(item, index) in returnValue" :key="index">
                            <div style="width:100%">质检项目分组：{{ item.qcGroupName }}</div>
                            <div style="width:100%">检验项目：{{ item.qcItemName }}</div>
                            <div class="fx">
                                <div style="width: 120px;">质检结果：</div>
                                <van-uploader v-if="item.qdtDefaultId.qdtDefaultId_itemId_moduleType == '5'"
                                    v-model="item.fileList" :max-count="1" :deletable="false" preview-size="5rem" />
                                <el-input size="default" v-else :disabled="routeQuery.taskStatus==4" clearable v-model="item.qcResult" placeholder="质检结果">
                                </el-input>
                            </div>
                            <div v-if="returnValue.length == 0"><van-empty description="暂无数据" /></div>
                        </div>
                    </div>
                    <!-- 屏号查看 -->
                    <el-drawer v-model="Screennumber_show" direction="btt" size="80vh" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div v-for="(item,index) in ScreennumberData" :key="index">
                            <div style="text-align: left;padding-bottom: 10px;">{{ item.momjobnumber }}-{{ item.momcomponentdrawingno }}</div>
                            <div style="display: flex;flex-wrap: wrap;" >
                                <div style="background-color: #409eff;color: white;padding: 4px 14px;border-radius: 2px;margin-right: 10px;" v-for="(item2,index2) in item.arr2" :key="index2">{{ item2.mombatchno }}</div>
                            </div>
                        </div>
                           
                    </el-drawer>
                    <!-- 选择批次号 -->
                    <el-drawer v-model="Batchnumber" direction="btt" size="90vh" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <div @click="Batchnumber = false">取消</div>
                            <div @click="Batchnumber = false">确定</div>
                        </div>
                        <div style="padding-top: 32px;text-align: left">
                            <el-checkbox v-model="checkAll" v-if="assemblyBatchNoList.length>0" :indeterminate="isIndeterminate"
                                @change="handleCheckAllChange"> 全选
                            </el-checkbox>
                            <el-checkbox-group v-model="checkedassemblyBatchNoList" @change="handleCheckedCitiesChange">
                                <el-checkbox v-for="item in assemblyBatchNoList" :key="item.id" :label="item.batchNo"
                                    :value="item.id">
                                    {{ item.batchNo }}
                                </el-checkbox>
                            </el-checkbox-group>
                            <div v-if="assemblyBatchNoList.length==0" style="padding: 100px 0;text-align: center;">暂无数据</div>
                        </div>
                    </el-drawer>
                    <!-- 选择人员 -->
                    <el-drawer v-model="drawer" direction="btt" size="5vh" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <div @click="drawer = false">取消</div>
                            <div @click="user_save">确定</div>
                        </div>
                        <div style="padding-top: 70px;">
                            <div class="userlist_center" v-for="(item, index) in userList" :key="index"
                                @click="name_click(index)">
                                <div :class="item.show == true ? 'userlist_name' : ''">
                                    <el-icon v-if="item.show == true" color="#1989fa" size="18">
                                        <Check />
                                    </el-icon>{{ index + 1 }}:{{ item.label }}
                                </div>
                            </div>
                        </div>
                    </el-drawer>
                    <!-- 预览弹出 -->
                    <el-drawer v-model="popup" direction="btt" size="90vh" style="z-index: 1000;"
                        :close-on-click-modal="true" title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <el-button type="" @click="popup = false" >取消</el-button>
                            <el-button type="primary" @click="submit_save" >提交</el-button>
                        </div>
                        <div style="padding-top: 70px;">
                            <div class="header_center" style="width: 100%;align-items: center;">信息模板：
                                <el-select v-model="Templateid" style="width: 70%;" disabled @change="Template_click"
                                    clearable placeholder="请选择">
                                    <el-option v-for="item in Templatedata" :key="item.id" :label="item.name"
                                        :value="item.id">
                                    </el-option>
                                </el-select>
                            </div>
                            <div class="header_center" style="width: 100%;align-items: center;">报工时间：
                                <el-date-picker style="width: 76%;" disabled v-model="qcReportingDate" clearable
                                    type="datetime" placeholder="报工时间" />
                            </div>
                            <div class="header_center" style="width: 100%;align-items: center;">
                                <div>批量报工：</div>
                                <div style="width: 80%">
                                    <div>
                                        <span v-for="(item, index) in checkedassemblyBatchNoList" :key="index">{{ item }}
                                            <span v-if="index != checkedassemblyBatchNoList.length - 1">，</span></span>
                                    </div>
                                </div>
                            </div>
                            <div class="header_center" style="width: 100%;padding-bottom: 0;align-items: center;">检验结果：
                                <span v-if="resulthg == '0'">合格</span>
                                <span v-if="resulthg == '1'">不合格</span>
                                <!-- <span v-else>未检</span> -->
                            </div>
                            <div>
                                <div class="center_view" v-for="(item0, index0) in qcItemVoList" :key="index0">
                                    <div style="padding-bottom: 10px;display: flex;justify-content: space-between;"
                                        @click="qcItemVoListclick(index0)">
                                        <div style="padding-left: 0;"><span>{{ index0 + 1 }}</span> <span>{{
                                            item0.groupName
                                                }}</span> </div>
                                        <div style="padding-right: 10px;" v-if="qcItemVoListindex == index0"><el-icon>
                                                <ArrowUp />
                                            </el-icon></div>
                                        <div style="padding-right: 10px;" v-else><el-icon>
                                                <ArrowDown />
                                            </el-icon></div>
                                    </div>
                                    <div v-for="(item, index) in item0.qcItems" v-if="qcItemVoListindex == index0"
                                        :key="index" style="width: 100%;">
                                        <div style="width: 100%;font-weight: 600;"><span>{{ Number(index) + 1 }}</span> {{
                                            item.name
                                            }}</div>
                                        <!-- 文本输入框 -->
                                        <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <!-- 数字输入框 没有小数点 -->
                                        <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index" oninput="value=value.replace(/[^0-9]/g,'')" v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <!-- 数字输入框 有小数点 -->
                                        <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <!-- 单选按钮 -->
                                        <div style="width: 100%;"
                                            v-if="item.moduleType == 3 && item.itemValue.length > 0">
                                            <div style="padding: 0 10px;">
                                                <el-radio disabled v-model="item.defaultValue" size="small"
                                                    :label="items" v-for="(items, indexs) in item.itemValue"
                                                    :key="indexs"></el-radio>
                                            </div>
                                        </div>
                                        <!-- 多选按钮 -->
                                        <div style="width: 100%;"
                                            v-if="item.moduleType == 4 && item.itemValue.length > 0">
                                            <div style="padding: 0 10px;">
                                                <el-checkbox-group v-model="item.defaultValue">
                                                    <el-checkbox disabled v-for="(item2, index2) in item.itemValue"
                                                        :key="index2" :label="item2"></el-checkbox>
                                                </el-checkbox-group>
                                            </div>
                                        </div>
                                        <!-- 文件上传 -->
                                        <div v-if="item.moduleType == 5" @click="getindex(index)">
                                            <div v-if="item.defaultValue.length < 1">暂无图片</div>
                                            <van-uploader v-if="item.defaultValue.length > 0" v-model="item0.fileList"
                                                :max-count="1" :deletable="false" preview-size="5rem" />
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </el-drawer>
                    <!-- 如果是102管屏的时候打开弹窗 -->
                    <el-drawer v-model="signature" direction="btt" size="75vh" :close-on-click-modal="false"
                        title="I am the title" :with-header="false">
                        <el-row justify="space-around" class="btn-group">
                            <el-button type="primary" @click="signature = false" size="large"
                                style="width: 35%;">取消</el-button>
                            <el-button type="primary" @click="submitchange" size="large"
                                style="width: 35%;">保存</el-button>
                        </el-row>
                        <div style="padding-bottom: 10px">
                           <div style="text-align: left;font-size: 16px;"> 检查时间：<span style="color: red;" >*</span> </div>
                             <el-date-picker style="width: 100%;"  v-model="checkTime" clearable type="datetime" placeholder="检查时间" />
                        </div>
                        <div style="padding-bottom: 10px">
                            <div style="text-align: left;font-size: 16px;"> 检查人：<span style="color: red;">*</span>
                            </div>
                            <el-input size="default" clearable v-model="username" maxlength="6" placeholder="请输入检查人姓名">
                            </el-input>
                        </div>
                        <div>
                            <div style="text-align: left;font-size: 16px"> 检查人电子签名：</div>
                            <el-button type="primary"
                                @click="addSignature">{{ !signature_image ? '去签名' : '重新签名' }}</el-button>
                            <img style="width: 100%;height: auto;" :src="signature_image" alt="">
                        </div>
                    </el-drawer>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" class="btn-group" v-if="routeQuery.taskStatus==3">
                        <el-button type="primary" icon="Back" @click="buttom_click(1)" size="large" style="width: 35%;">返回</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;">{{ routeQuery.taskStatus >= 3 ? '保存' : '预览' }}</el-button>
                    </el-row>
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import SignatureBoard from '@/components/SignatureBoard.vue'
import { onMounted, ref, computed } from "vue";
import axios from 'axios';
import { $get, $post, $put, $del } from "@/utils/request";
import utils from "@/utils/utils.ts";
import { ElMessage } from 'element-plus';
const handleCheckAllChange = (val: boolean) => {
    let arrlist:any[] = []
    assemblyBatchNoList.value.forEach((item:any) => {
        arrlist.push(item.batchNo)
    });
    checkedassemblyBatchNoList.value = val ? arrlist : []
    isIndeterminate.value = false
}
const handleCheckedCitiesChange = (value: string[]) => {
    const checkedCount = value.length
    checkAll.value = checkedCount === assemblyBatchNoList.value.length
    isIndeterminate.value = checkedCount > 0 && checkedCount < assemblyBatchNoList.value.length
}
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        Object.assign(routeQuery.value, params)
    }
    getQcPerformTime()
    checkedassemblyBatchNoList.value = routeQuery.value.checkedassemblyBatchNoList
    getDefaultLoginPersonAndTeam('');  //获取当前登录人
    getuserList();   //获取派工人员数据
    getTemplate();   //获取模板数据
    get_FormName();  //根据表单模版ID 或者名称查询对应的数据
    getsignatureList();  //获取签名的数据
    getassemblyBatchNo()
    if (routeQuery.value.taskStatus >= 3) {
        getCompletedList()
    }
    actionUrl.value = location.host
})
let Screennumber_show=ref(false) //屏号查询弹窗
let ScreennumberData=ref<listType[]>([])   //屏号列表数据
let actionUrl = ref('')  //获取当前浏览器地址
let imguploadindex = ref('')
let routeQuery:any = ref({
    dispatchOrderId: {
        dispatchOrderId: ''
    }
})//上一个页面的传参
let resulthg = ref('0')
let qcReportingDate = ref('')   //报工时间
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
let checkTime=ref('')
let signatureList = ref<listType[]>([])   //返回的签名数组
let Signature = ref(false) //打开电子签名组件
let signature_image = ref('')  //签名完成的照片
let username = ref('')   //姓名签名
let signature = ref(false)   //102管屏的时候打开的弹窗
let drawer = ref(false)   //自定义人员选择弹窗
let popup = ref(false)    //预览弹窗
let Batchnumber = ref(false)  //批次号弹窗
let Templateid = ref('')    //信息模板选择的id
let qcItemVoListindex = ref(-1)   //项次展开收起下标
let qcItemVoList = ref<listType[]>([])   //信息模板详情
let returnValue = ref<listType[]>([])   //已完成的数据显示
// 下拉选择模板数据
let Templatedata = ref<listType[]>([])
let userList = ref<listType[]>([])   //人员选择数据
let userdata = ref<listType[]>([])   //人员已选后
let approvalSignature = ref('0')  //是否签名->approvalSignature：（0：否，1：是）
let assemblyBatchNoList = ref<listType[]>([])   //批次号数据
let checkedassemblyBatchNoList = ref<listType[]>([])
let checkAll = ref(false)
let isIndeterminate = ref(true)
// 获取报工时间
async function getQcPerformTime() {
  let data = {
    datalist: [{ name: "reportSourceId", value: routeQuery.value.id }],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcreportrecordpage_frm/extension/filter",
    utils.axiosdata(data)
  );
  if (res.returnValue.result.length > 0) {
    if (res.returnValue.result[0].reportType == 1) {
      qcReportingDate.value =
        res.returnValue.result[0].reportTime || utils.datachange("", "");
    }
  } else {
    qcReportingDate.value = utils.datachange("", "");
  }
}
// 点击屏号查看
async function Screennumber(){
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/hardnessCheck/hardnessCheckService/queryScreenNumber102/' + routeQuery.value.htFurnaceNumber)
    if(res.code==200){
        Screennumber_show.value=true
        if(res.data&&res.data.length>0){
            // 遍历原数组
            const result:any = [];
            res.data.forEach(item => {
                item.arr2=[]
            // 检查是否已有该 name 的项
            const existing:any =  result.find((entry:any) => entry.momjobnumber === item.momjobnumber);
            if (existing) {
                // 如果已有，则将 sex 添加到 arr2 中
                existing.arr2.push({mombatchno: item.mombatchno});
            } else {
                // 如果没有该 name 的项，则新建
                result.push({momjobnumber: item.momjobnumber,momcomponentdrawingno: item.momcomponentdrawingno, arr2: [{mombatchno: item.mombatchno}]});
            }
            });
            result.forEach(item=>{
                item.arr2.forEach(items=>{
                    items.mombatchno2=items.mombatchno.split('#')[0]
                })
                item.arr2.sort((a,b)=>{
                    return a.mombatchno2-b.mombatchno2
                })
            })
            ScreennumberData.value=result
        }else{
            ScreennumberData.value=[]
        }
    }else{
        ElMessage.success(res.message);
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
// 删除图片
async function del_images() {
    let res = await $del('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + qcItemVoList.value[qcItemVoListindex.value].qcItems[imguploadindex.value].defaultValue[0].id)
    if (res) {
        qcItemVoList.value[qcItemVoListindex.value].qcItems[imguploadindex.value].defaultValue = []
        qcItemVoList.value[qcItemVoListindex.value].fileList = []
    }
}
// 图片上传中
const afterRead = (file:any) => {
    uploadimg(file)
};
// 获取图片上传的index
function getindex(e:any) {
    imguploadindex.value = e
}
// 上传图片
function uploadimg(file:any) {
    const formData = new FormData()
    formData.append('files', file.file)
    axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData,
        {
            headers: { //头部参数
                'Content-Type': 'multipart/form-data'
                // header('Access-Control-Allow-Origin:*')
            }
        }).then(function (res) { //请求成功
            if (res.data) {
                ElMessage.success('图片上传成功');
                let datas = [{ id: res.data, url: 'http://' + actionUrl.value + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + res.data, isImage: true }]
                qcItemVoList.value[qcItemVoListindex.value].qcItems[imguploadindex.value].defaultValue = [res.data]
                qcItemVoList.value[qcItemVoListindex.value].fileList = datas
            }
        })
}
//   获取当前登录人姓名 
async function getDefaultLoginPersonAndTeam(params: any) {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam')
    if (res.status == 200) {
        if (res.data && res.data.length > 0) {
            username.value = res.data[0].employeename
        } else {
            ElMessage.error('获取当前登录人失败！'); return
        }
    } else {
        ElMessage.error(res.info); return
    }
}
// 获取签名数据
async function getsignatureList() {
    let data = {
        datalist: [{ name: 'weldQcTaskid', value: routeQuery.value.id }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcperformdocument_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
        signatureList.value = res.returnValue.result
        username.value = res.returnValue.result[0].userCode
        signature_image.value = res.returnValue.result[0].qcAttachment
    }
}
// 点击去签名
function addSignature() {
    signature.value = false
    Signature.value = true
}
function convertBase64UrlToBlob(urlData:any, type:any) {/*将base64转换成可用formdata提交的文件,urlData base64的url,type 0图片 1视频 */
    var bytes = window.atob(urlData.split(',')[1]);        //去掉url的头，并转换为byte 
    //处理异常,将ascii码小于0的转换为大于0  
    var ab = new ArrayBuffer(bytes.length);
    var ia = new Uint8Array(ab);
    for (var i = 0; i < bytes.length; i++) {
        ia[i] = bytes.charCodeAt(i);
    }
    return new Blob([ab], { type: type == 0 ? 'image/png' : 'image/mp4' });
}
// 输入名称 弹窗确定事件 
async function submitchange() {
    if(!checkTime.value){
        ElMessage.error('请选择检查时间');return
    }
    if (!username.value) {
        ElMessage.error('请输入检查人姓名'); return
    }
    if (username.value.length < 2) {
        ElMessage.error('检查人姓名最少输入两个字'); return
    }
    // if(!signature_image.value){
    //     ElMessage.error('请点击去签名！');return
    // }
  
    let dataChange:any[]= []
    returnValue.value.forEach((item:any, index:any) => {
        dataChange.push({
            ChangeType: "Modify",
            ChangeInfo: {
                DataId: item.id,
                qcResult: item.qcResult
            }
        })
    })
      let datas = {
        dataChange: dataChange
    }
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm', datas)
    if (res.innerDataChange.length > 0) {
        signature.value = false
        ElMessage.success('保存成功！');
        // if (signature_image.value) {
            let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcPerformDocument', {
                id: signatureList.value.length > 0 ? signatureList.value[0].id : '',
                checkTime:utils.datachange(checkTime.value,''),
                qcAttachment: signature_image.value,
                weldQcTaskid: routeQuery.value.id,
                userCode: username.value
            })
        // }

        if (!res) {
            routeQuery.value.taskStatus=4
            getsignatureList()
        }
    }


}
// 签名关闭弹窗事件
function bindCloseFlag() {
    signature.value = true
    Signature.value = false
}
// 签名完成点击保存按钮
function seaveImages(e: any) {
    signature.value = true
    Signature.value = false
    signature_image.value = e
    // console.log('签名完成',e)
}
// 点击分组展开收起
function qcItemVoListclick(e: any) {
    qcItemVoListindex.value = qcItemVoListindex.value == e ? -1 : e
}
// 选择完成人员后确定按钮
function user_save(e: any) {
    let userids: Array<{}> = []
    userList.value.forEach((item: any) => {
        if (item.show == true) {
            userids.push({
                'id': item.userCode,
                'label': item.label
            })
        }
    })
    userdata.value = userids
    if (e == 1) {

    } else {
        drawer.value = false
    }
}
// 选择用户
function name_click(e: any) {
    userList.value.forEach((item: any, index: any) => {
        if (e == index) {
            item.show = !item.show
        }
    })
    user_save(1)
}
// 点击选择批次号
function Batchnumber_change() {
    getassemblyBatchNo()
    Batchnumber.value = true
}
// 获取人员数据
async function getCompletedList() {
    let data = {
        datalist: [{ name: 'qcRelationId', value: routeQuery.value.id }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter', axiosdata(data))
    res.returnValue.result.forEach((item:any) => {
        if (item.qdtDefaultId.qdtDefaultId_itemId_moduleType == '5') {
            item.fileList = [{ id: item.qcResult, url: 'http://' + actionUrl.value + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + item.qcResult, isImage: true }]
        }
    })
    returnValue.value = res.returnValue.result
}
// 获取批次号数据
async function getassemblyBatchNo() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/' + routeQuery.value.id + '/assemblyBatchNo')
    if (res.length > 0) {
        assemblyBatchNoList.value = res
    } else {
        assemblyBatchNoList.value = []
    }
}
// 获取人员数据
async function getuserList() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers', { teamNames: ['质检班组'] })
    if (res.length > 0) {
        res.forEach((item: any) => {
            item.label = item.teamName + '_' + item.userName
            item.show = false
        })
        userList.value = res
        getuser()
    }
}
// 获取当前用户ID
async function getuser() {
    let res = await $get('/api/runtime/sys/v1.0/websession')
    if (res.sessionId) {
        let sessionId = ref({})    //信息模板选择的id
        userList.value.forEach((item: any) => {
            if (res.sessionId == item.userCode) {
                item.show = true
                sessionId = item
            }
        })
        userdata.value = sessionId.value ? [sessionId] : []
    }
}

// 获取信息模板数据
async function getTemplate() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate', {
        qcFormTemplateId: routeQuery.value.qcFormTemplateId,
        qcStandardId: routeQuery.value.qcStandardId
    })
    if (res.length > 0) {
        Templatedata.value = res
    }
}

// 获取信息模板详情数据
async function getTemplate_detail(id: any) {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/app/' + id)
    if (res.qcGroups.length > 0) {
        res.qcGroups.forEach((item1: any) => {
            item1.fileList = []
            item1.qcItems.forEach((item: any) => {
                (item.itemValue2 = item.itemValue),
                    (item.itemValue = item.itemValue
                        ? item.itemValue.split(",")
                        : []),
                    (item.defaultValue = item.defaultValue
                        ? item.defaultValue.split(",")
                        : []);
                item.resultSetsNum = item.resultSetsNum;
                if (
                    (item.qcType == 3 && item.moduleType == 1) ||
                    (item.qcType == 3 && item.moduleType == 2) ||
                    (item.qcType == 2 && item.moduleType == 2) ||
                    (item.qcType == 1 && item.moduleType == 2) ||
                    (item.qcType == 2 && item.moduleType == 1)
                ) {
                    let resultSetsNum:any = [];
                    for (let index = 0; index < item.resultSetsNum; index++) {
                        resultSetsNum.push({ value: "" });
                    }
                    item.resultSetsNum = resultSetsNum;
                }
            });
            item1.qcItems.forEach((item: any) => {
                if (
                    Array.isArray(item.defaultValue) &&
                    Array.isArray(item.resultSetsNum)
                ) {
                    item.defaultValue.forEach((it: any, in1: any) => {
                        item.resultSetsNum.forEach((it2: any, in2: any) => {
                            if (in1 == in2) {
                                it2.value = it;
                            }
                        });
                    });
                }
                if (item.moduleType == 3 && item.itemValue.length > 0) {
                    item.defaultValue = item.defaultValue[0];
                }
                if (item.defaultValue) {
                    item1.fileList = [{
                        id: item.defaultValue[0],
                        url: 'http://' + actionUrl.value + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + item.defaultValue[0], isImage: true
                    }]
                }

            });
        })
        qcItemVoList.value = res.qcGroups
    } else {
        qcItemVoList.value = [qcItemVoList.value]
    }
}
// 参数封装方法
function axiosdata(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
        e.datalist.forEach((item: any) => {
            FilterConditions.push({
                "FilterField": item.name,   //字段名
                "Compare": item.Compare,   //默认0  需要模糊查询就传6
                "Value": item.value,   //参数值
                "Relation": 1,
                "Expresstype": 0,
            })
        })
    }
    // relation":0   //如果是最后一个就加上这个
    if (FilterConditions.length > 0) {
        FilterConditions.forEach((item: any, index) => {
            if (FilterConditions.length - 1 == index) {
                item.relation = 0
            }
        })
        // FilterConditions[FilterConditions.length-1].relation=0 
    }
    let datas = {
        "entityFilter": {
            "FilterConditions": FilterConditions,
            "SortConditions": [],
            "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
            "Pagination": {
                "PageIndex": e ? e.pageNumber : 0,
                "PageSize": e ? e.pageSize : 0,
                "PageCount": 0,
                "TotalCount": 0
            }
        }
    }
    return datas
}
// 参数封装方法 焊缝明细参数
function axiosdata2(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
        e.datalist.forEach((item: any) => {
            if (item.Lbracket) {
                FilterConditions.push({
                    "FilterField": item.name,   //字段名
                    "Compare": item.Compare,   //默认0  需要模糊查询就传6
                    "Value": item.value,   //参数值
                    "Relation": item.Relation || 1,
                    'Lbracket': item.Lbracket,
                    "Expresstype": 0,
                })
            } else if (item.Rbracket) {
                FilterConditions.push({
                    "FilterField": item.name,   //字段名
                    "Compare": item.Compare,   //默认0  需要模糊查询就传6
                    "Value": item.value,   //参数值
                    "Relation": item.Relation || 1,
                    'Rbracket': item.Rbracket,
                    "Expresstype": 0,
                })
            } else {
                FilterConditions.push({
                    "FilterField": item.name,   //字段名
                    "Compare": item.Compare,   //默认0  需要模糊查询就传6
                    "Value": item.value,   //参数值
                    "Relation": item.Relation || 1,
                    "Expresstype": 0,
                })
            }

        })
    }
    // relation":0   //如果是最后一个就加上这个
    if (FilterConditions.length > 0) {
        FilterConditions.forEach((item: any, index) => {
            if (FilterConditions.length - 1 == index) {
                item.relation = 0
            }
        })
    }
    let datas = {
        "entityFilter": {
            "FilterConditions": FilterConditions,
            "SortConditions": [],
            "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
            "Pagination": {
                "PageIndex": e ? e.pageNumber : 0,
                "PageSize": e ? e.pageSize : 0,
                "PageCount": 0,
                "TotalCount": 0
            }
        }
    }
    return datas
}
//   选择模板事件
function Template_click(id: any) {
    if(!id){
        qcItemVoList.value=[];return
    }
    getTemplate_detail(id)
}
function removeItemdata(){
    sessionStorage.removeItem('qcTaskType')
    sessionStorage.removeItem('qcFormTemplateId')
    sessionStorage.removeItem('assemblyBatchNo')
    sessionStorage.removeItem('taskStatus')
    sessionStorage.removeItem('jobNumber')
    sessionStorage.removeItem('partDrawingNumber')
    sessionStorage.removeItem('pDrawingNumber')
}

// 报工
async function submit_save() {
    let reportWorkerIds: Array<{}> = []
    userdata.value.forEach((item: any) => {
        reportWorkerIds.push(item.id)
    })
    let checkedassemblyBatchNoListarrlist = [routeQuery.value.id]
    checkedassemblyBatchNoList.value.forEach((item:any) => {
        assemblyBatchNoList.value.forEach((item2:any) => {
            if (item == item2.batchNo) {
                checkedassemblyBatchNoListarrlist.push(item2.id)
            }
        });
    });
    let datas: any = {
        id: checkedassemblyBatchNoList.value.length > 0 ? checkedassemblyBatchNoListarrlist.join(',') : routeQuery.value.id, //普通质检任务
        reportWorkerIds: reportWorkerIds, //报工人Id(多个用逗号隔开)
        qdtDefaultId: Templateid.value, //数据模版ID
        qcReportingDate: qcReportingDate.value,  //报工时间
        qcTypeInResults: [],
        qualified: resulthg.value
    };
    qcItemVoList.value.forEach((item1: any) => {
        item1.qcItems.forEach((item: any, index: any) => {
            if (
                (item.qcType == 3 && item.moduleType == 1) ||
                (item.qcType == 3 && item.moduleType == 2) ||
                (item.qcType == 2 && item.moduleType == 2) ||
                (item.qcType == 1 && item.moduleType == 2) ||
                (item.qcType == 2 && item.moduleType == 1)
            ) {
                let defaultValue2:any = [];
                for (let index = 0; index < item.resultSetsNum.length; index++) {
                    defaultValue2.push(item.resultSetsNum[index].value);
                }
                item.defaultValue2 = defaultValue2;
            }
            if (item.moduleType == 4) {
                let defaultValue2: Array<{}> = []
                item.defaultValue.forEach((item2: any) => {
                    defaultValue2.push(item2);
                });
                item.defaultValue2 = defaultValue2;
            } else if (item.moduleType == 3) {
                item.defaultValue2 = [item.defaultValue];
            } else if (item.moduleType == 5) {
                item.defaultValue2 = [item.defaultValue];
            }
            datas.qcTypeInResults.push({
                id: "", //数据ID 不传值可选
                qcRelationId: "", //普通质检ID,探伤片位ID 不传值可选
                qdtDefaultId: item.qdtDefaultId,
                qcGroupName: item.groupName, //项次分组名称
                qcItemName: item.name, //项次名称
                qcResult: item.defaultValue2
                    ? item.defaultValue2.join(",")
                    : item.defaultValue2, //默认值(多个用逗号隔开)
            });
        });
    })
    await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn', datas)
    ElMessage.success('报工成功！');
    if(routeQuery.value.isreturn==='true'){
        window.localStorage.setItem('Qualitytesting_ZLJC','true')
        sessionStorage.removeItem('qcFormTemplateId')
        removeItemdata()
        if(sessionStorage.getItem('luciflag')=='101'){
            window.history.replaceState(null, "", window.origin+"/hqy/mobile/vue2/index.html#/HotFurnaceBatch101");
            window.history.go(0);
            return
        }
        if(sessionStorage.getItem('luciflag')=='102'){
            window.history.replaceState(null, "", window.origin+"/hqy/mobile/vue2/index.html#/HotFurnaceBatch102");
            window.history.go(0);
            return
        }
        if(sessionStorage.getItem('luciflag')=='103'){
            window.history.replaceState(null, "", window.origin+"/hqy/mobile/vue2/index.html#/HotFurnaceBatch103");
            window.history.go(0);
            return
        }
    }else if(routeQuery.value.waterpressure==='true'){
        removeItemdata()
        sessionStorage.removeItem('qcFormTemplateId')
        if(sessionStorage.getItem('luciflag')=='101'){
            window.history.replaceState(null, "", window.origin+"/lxd/mobile/inner/index.html#/shuiya101");
            window.history.go(0);
            return
        }
        if(sessionStorage.getItem('luciflag')=='102'){
            window.history.replaceState(null, "", window.origin+"/lxd/mobile/inner/index.html#/shuiya102");
            window.history.go(0);
            return
        }
    }else{
        let arr=[routeQuery.value.assemblyBatchNo]
         checkedassemblyBatchNoList.value=checkedassemblyBatchNoList.value.concat(arr)
        window.sessionStorage.setItem('checkedassemblyBatchNoList',JSON.stringify(checkedassemblyBatchNoList.value))
        let qcFormTemplateId=window.sessionStorage.getItem('qcFormTemplateId')
        if(qcFormTemplateId){
            if(qcFormTemplateId=='f2d3fec3-affe-4d2c-a434-eb0863f017a9'){
                window.sessionStorage.setItem('qcFormTemplateId','3220a181-4a62-40a5-a9f4-f3e73a028c48')
                window.sessionStorage.setItem('partDrawingNumber',routeQuery.value.partDrawingNumber)
                window.sessionStorage.setItem('jobNumber',routeQuery.value.jobNumber)
            }else{
                sessionStorage.removeItem('checkedassemblyBatchNoList')
            }
        }else{
            sessionStorage.removeItem('checkedassemblyBatchNoList')
        }
        window.history.go(-1);
    }
}
// 根据表单模版ID 或者名称查询对应的数据 是否签名->approvalSignature：（0：否，1：是）
async function get_FormName() {
    let data: any = {
        datalist: [{ name: 'id', value: routeQuery.value.qcFormTemplateId }],
        IsUsePagination: false
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
        approvalSignature.value = res.returnValue.result[0].approvalSignature
    }
}
// 确定
async function buttom_click(e: any) {
    if (e == 1) {
        window.history.go(-1); return
    }
    if (routeQuery.value.taskStatus >= 3) {
        if (returnValue.value.length == 0) {
            ElMessage.error('暂无可保存的数据！'); return
        }
        // approvalSignature.value=='1' returnValue.value[0].qcGroupName=='102管屏水压自检'
        if (approvalSignature.value == '1') {
            checkTime.value=utils.datachange('','')
            signature.value = true
        } else {
           
            let dataChange:any[]= []
            returnValue.value.forEach((item:any, index:any) => {
                dataChange.push({
                    ChangeType: "Modify",
                    ChangeInfo: {
                        DataId: item.id,
                        qcResult: item.qcResult
                    }
                })
            })
             let datas = {
                dataChange:dataChange
            }
            let res = await $put('/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm', datas)
            if (res.innerDataChange.length > 0) {
                ElMessage.success('保存成功！');
            }

        }
        return
    }
    return
    if (!Templateid.value) {
        ElMessage.error('请先选择信息模板'); return
    }
    if (!qcReportingDate.value) {
        ElMessage.error('请选择报工时间'); return
    }
    // if (userdata.value.length == 0) {
    //     ElMessage.error('请选择执行人员'); return
    // }

    popup.value = true; return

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
    content: '';
}
</style>