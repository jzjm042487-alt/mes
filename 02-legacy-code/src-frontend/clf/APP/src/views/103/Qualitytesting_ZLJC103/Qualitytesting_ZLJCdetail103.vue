<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <div v-if="Signature == true">
                        <SignatureBoard @bindCloseFlag="bindCloseFlag" @seaveImages="seaveImages"></SignatureBoard>
                    </div>
                    <div class="header_box">
                        <div class="header_view">
                            <div style="display: flex;flex-wrap: wrap;">
                                <div class="header_center">工号：{{ routeQuery.jobNumber || '-' }}</div>
                                <div class="header_center">部件图号：{{ routeQuery.partDrawingNumber || '-' }}</div>
                                <div class="header_center">部件名称：{{ routeQuery.partDrawingName || '-' }}
                                </div>
                                <div class="header_center">
                                    零件图号：{{ routeQuery.dispatchOrderId_componentDrawingNumber || '-' }}</div>
                                <div class="header_center" style="width: 100%;">零件名称：<div style="width:80%">
                                        {{ routeQuery.dispatchOrderId_componentDrawingName || '-' }}</div>
                                </div>
                                <div class="header_center">质检点位：{{ routeQuery.qcPointTypeName || '-' }}</div>

                                <div class="header_center">批次号：{{ routeQuery.assemblyBatchNo || '-' }}</div>
                                <div class="header_center" style="width: 100%;">检验标准：{{ routeQuery.qcStandardName || '-'
                                    }}</div>
                                <div class="header_center" style="width: 100%;">
                                    表单名称：{{ routeQuery.qcFormTemplateName || '-' }}</div>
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
                                    <el-date-picker style="width: 76%;" :disabled="routeQuery.taskStatus <= 3" v-model="qcReportingDate" clearable
                                        type="datetime" placeholder="报工时间" />
                                </div>
                                <div class="header_center" style="width: 100%;padding-bottom: 0;align-items: center;">
                                    检验结果：
                                    <el-select v-model="resulthg" style="width: 76%;" :disabled="routeQuery.taskStatus <= '3'" placeholder="请选择">
                                        <el-option label="合格" value="0"></el-option>
                                        <el-option label="不合格" value="1"></el-option>
                                    </el-select>
                                </div>
                                <div class="header_center" v-if="signatureList.length > 0"
                                    style="width: 100%;align-items: center;" v-for="(item, index) in signatureList"
                                    :key="index">检查人：
                                    {{ item.userCode }}
                                    <img :src="item.qcAttachment" style="width:50%;height: 80px" alt="签名图片">
                                </div>
                            </div>
                        </div>
                        <div v-if="routeQuery.taskStatus < '3'" style="padding-top: 10px;"></div>
                        <div class="fx" v-if="routeQuery.taskStatus < '3'"
                            style="align-items: center;justify-content: space-between;width: 96%;margin: auto">
                            <div style="font-size: 16px">批量报工</div>
                            <el-button type="primary" @click="Batchnumber_change">选择批量报工</el-button>
                        </div>
                        <div class="header_center" v-if="checkedassemblyBatchNoList2.length > 0"
                            style="width: 96%;margin: auto;padding-bottom: 0;padding-top: 10px;">
                            <div><span v-for="(item, index) in checkedassemblyBatchNoList2" :key="index">
                                    <span>{{ guolv(item) }}</span>
                                    <span v-if="index != checkedassemblyBatchNoList2.length - 1">，</span></span></div>
                        </div>
                    </div>
                    <div style="padding-top: 10px;"></div>
                    <div style=" height: 50vh; overflow: auto;padding-bottom:80px " v-if="routeQuery.taskStatus < 3">
                        <div class="center_view" v-for="(item0, index0) in qcItemVoList" :key="index0">
                            <div style="padding-bottom: 10px;display: flex;justify-content: space-between;"
                                @click="qcItemVoListclick(index0)">
                                <div style="padding-left: 0;"><span>{{ index0 + 1 }}</span> <span>{{ item0.groupName
                                }}</span> </div>
                                <div style="padding-right: 10px;" v-if="item0.show == true"><el-icon>
                                        <ArrowUp />
                                    </el-icon></div>
                                <div style="padding-right: 10px;" v-else><el-icon>
                                        <ArrowDown />
                                    </el-icon></div>
                            </div>
                            <div v-for="(item, index) in item0.qcItems" v-if="item0.show == true" :key="index"
                                style="width: 100%;">
                                <div style="width: 100%;font-weight: 600;"><span>{{ Number(index) + 1 }}</span> {{ item.name }}
                                </div>
                                <div v-if="item.dynamicValue == 1">
                                    <el-select multiple v-if="item.moduleType == 4" v-model="item.resultSetsNum"
                                        filterable clearable @visible-change="dynamicValue_change(item)"
                                        style="width: 90%;" placeholder="请选择">
                                        <el-option v-for="(items, indexs) in item.defaultValue3" :key="indexs" :label="items"
                                            :value="items"></el-option>
                                    </el-select>
                                    <el-select v-else v-model="item.resultSetsNum" filterable clearable
                                        @visible-change="dynamicValue_change(item)" style="width: 90%;"
                                        placeholder="请选择">
                                        <el-option v-for="(items, indexs) in item.defaultValue3" :key="indexs" :label="items"
                                            :value="items"></el-option>
                                    </el-select>
                                </div>
                                <div v-else>
                                    <!-- 文本输入框 -->
                                    <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                                        v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                        <div style="padding: 10px 0;" v-if="item.resultSetsNum.length>1">第{{ Number(indexs)+ 1 }}组：</div>
                                        <el-input size="" type="text" :key="index" v-model="items.value"
                                            placeholder="请输入"></el-input>
                                    </div>
                                    <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                                        v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                        <div style="padding: 10px 0;" v-if="item.resultSetsNum.length>1">第{{ Number(indexs)+ 1 }}组：</div>
                                        <el-input size="" type="text" :key="index" v-model="items.value"
                                            placeholder="请输入"></el-input>
                                    </div>
                                    <!-- 数字输入框 没有小数点 -->
                                    <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                                        v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                        <div style="padding: 10px 0;" v-if="item.resultSetsNum.length>1">第{{ Number(indexs)+ 1 }}组：</div>
                                        <el-input-number size="large" placeholder="整数" v-model="items.value"
                                            :precision="0" :step="1" :min="1" :max="1000" />
                                    </div>
                                    <!-- 数字输入框 有小数点 -->
                                    <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                                        v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                        <div style="padding: 10px 0;" v-if="item.resultSetsNum.length>1">第{{ Number(indexs)+ 1 }}组：</div>
                                        <el-input-number size="large" placeholder="位小数" v-model="items.value"
                                            :step="0.5" :min="0" :max="1000" />
                                    </div>
                                    <!-- 单选按钮 -->
                                    <div style="width: 100%;" v-if="item.moduleType == 3 && item.itemValue.length > 0">
                                        <div style="padding: 0 10px;" >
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
                                    <div v-if="item.moduleType == 5" @click="getindex(index, index0)">
                                        <div v-if="item.defaultValue.length < 1">
                                            <van-uploader :after-read="afterRead" :multiple="false"
                                              accept="image/*" :before-read="beforeRead"
                                                :max-count="1">
                                                <van-button icon="plus" size="mini" type="primary">上传文件</van-button>
                                            </van-uploader>
                                        </div>
                                        <div v-else>
                                            <van-uploader v-model="item.fileList" :max-count="1"
                                                :before-delete="beforedelete" :deletable="true" preview-size="5rem" />
                                            <van-uploader v-if="item.fileList.length < 9" :after-read="afterRead"
                                                :before-read="beforeRead" :multiple="false"
                                                  accept="image/*" :max-count="1">
                                                <van-button icon="plus" size="mini" type="primary">上传文件</van-button>
                                            </van-uploader>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div v-else style="height:50vh;overflow:auto;">
                        <div class="center_views" v-for="(item, index) in returnValue" :key="index">
                            <div style="width:100%">质检项目分组：{{ item.qcGroupName }}</div>
                            <div style="width:100%">检验项目：{{ item.qcItemName }}</div>
                            <div style="width: 100%;display: flex; justify-content: flex-start;">
                                <div >质检结果：</div> 
                                <el-input style="width: 70%;" size="default" clearable
                                    v-model="item.qcResult" placeholder="质检结果">
                                </el-input>
                            </div>
                            <div v-if="returnValue.length == 0"><van-empty description="暂无数据" /></div>
                        </div>
                    </div>
                    <!-- 选择批次号 -->
                    <el-drawer v-model="Batchnumber" direction="btt" size="90vh" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <div @click="Batchnumber = false">取消</div>
                            <div @click="Batchnumber = false">确定</div>
                        </div>
                        <div style="padding-top: 32px;text-align: left">
                            <el-checkbox v-model="checkAll" v-if="assemblyBatchNoList.length > 0"
                                :indeterminate="isIndeterminate" @change="handleCheckAllChange"> 全选
                            </el-checkbox>
                            <el-checkbox-group v-model="checkedassemblyBatchNoList" @change="handleCheckedCitiesChange">
                                <el-checkbox v-for="item in assemblyBatchNoList" :key="item.id" :label="item.batchNo"
                                    :value="item.id">
                                    {{ item.pDrawingNumber }}/{{ item.assemblyBatchNo || 'null' }}
                                </el-checkbox>
                            </el-checkbox-group>
                            <div v-if="assemblyBatchNoList.length == 0"
                                style="padding: 100px 0;text-align: center;">暂无数据</div>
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
                                        <span v-for="(item, index) in checkedassemblyBatchNoList2" :key="index">
                                            <span>{{ guolv(item) }}</span>
                                            <span v-if="index != checkedassemblyBatchNoList2.length - 1">，</span></span>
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
                                        <div style="padding-right: 10px;" v-if="item0.show == true"><el-icon>
                                                <ArrowUp />
                                            </el-icon></div>
                                        <div style="padding-right: 10px;" v-else><el-icon>
                                                <ArrowDown />
                                            </el-icon></div>
                                    </div>
                                    <div v-for="(item, index) in item0.qcItems" v-if="item0.show == true" :key="index"
                                        style="width: 100%;">
                                        <div style="width: 100%;font-weight: 600;"><span>{{ Number(index) + 1 }}</span> {{
                                            item.name
                                            }}</div>
                                        <!-- 动态表单 dynamicValue==1 -->
                                        <div v-if="item.dynamicValue == 1">
                                            <el-select multiple v-if="item.moduleType == 4" v-model="item.resultSetsNum"
                                                filterable clearable disabled @visible-change="dynamicValue_change(item)"
                                                style="width: 90%;" placeholder="请选择">
                                                <el-option v-for="(items, indexs) in item.defaultValue3" :key="indexs" :label="items"
                                                    :value="items"></el-option>
                                            </el-select>
                                            <el-select v-else disabled v-model="item.resultSetsNum" filterable clearable
                                                @visible-change="dynamicValue_change(item)" style="width: 90%;"
                                                placeholder="请选择">
                                                <el-option v-for="(items, indexs) in item.defaultValue3" :key="indexs" :label="items"
                                                    :value="items"></el-option>
                                            </el-select>
                                        </div>
                                        <div v-else>
                                            <!-- 文本输入框 -->
                                            <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                                                v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                                <div style="padding: 10px 0;">第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            </div>
                                            <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                                                v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                                <div style="padding: 10px 0;" >第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            </div>
                                            <!-- 数字输入框 没有小数点 -->
                                            <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                                                v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                                <div style="padding: 10px 0;" >第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
                                            </div>
                                            <!-- 数字输入框 有小数点 -->
                                            <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                                                v-for="(items, indexs) in item.resultSetsNum" :key="indexs">
                                                <div style="padding: 10px 0;" >第{{ Number(indexs)+ 1 }}组：{{ items.value }}</div>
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
                                            <div v-if="item.moduleType == 5" @click="getindex(index, index0)">
                                                <div v-if="item.defaultValue.length < 1">暂无图片</div>
                                                <van-uploader v-if="item.defaultValue.length > 0"
                                                    v-model="item.fileList" :preview-full-image="false"
                                                    :preview-icon="false" :max-count="1" :deletable="false"
                                                    preview-size="5rem" />
                                            </div>
                                           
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
                            <div style="text-align: left;font-size: 16px;"> 检查人：<span style="color: red;">*</span>
                            </div>
                            <el-input size="default" clearable v-model="username" maxlength="6" placeholder="请输入检查人姓名">
                            </el-input>
                        </div>
                        <div>
                            <div style="text-align: left;font-size: 16px"> 检查人电子签名：</div>
                            <el-button type="primary" @click="addSignature">{{ !signature_image ? '去签名' : '重新签名'
                            }}</el-button>
                            <img style="width: 100%;height: auto;" :src="signature_image" alt="">
                        </div>
                    </el-drawer>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" class="btn-group">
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
import utils from '@/utils/utils';
import { $get, $post, $put, $del } from "@/utils/request";
import { ElMessage, ElLoading } from 'element-plus';
let checkedassemblyBatchNoList2=ref([])
const handleCheckAllChange = (val: boolean) => {
    let arrlist:any[] = []
    let ids:any[] = []
    assemblyBatchNoList.value.forEach((item:any) => {
        arrlist.push(item.batchNo)
        ids.push(item.id)
    });
    checkedassemblyBatchNoList.value = val ? ids : []
    checkedassemblyBatchNoList2.value = val ? arrlist : []
    isIndeterminate.value = false
}
const handleCheckedCitiesChange = (value: string[]) => {
    const checkedCount = value.length
    checkAll.value = checkedCount === assemblyBatchNoList.length
    isIndeterminate.value = checkedCount > 0 && checkedCount < assemblyBatchNoList.value.length
    let arrlist:any[] = []
    value.forEach((item:any)=>{
        assemblyBatchNoList.value.forEach((items:any)=>{
                 if(item==items.batchNo){
                    arrlist.push(items.pDrawingNumber+'/'+items.assemblyBatchNo+'/'+items.id)
                 }
        })
    })
    checkedassemblyBatchNoList2.value=arrlist
}
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        Object.assign(routeQuery.value, params)
    }
    getQcPerformTime()
    checkedassemblyBatchNoList.value = routeQuery.value.checkedassemblyBatchNoList
    if (window.sessionStorage.getItem('checkedassemblyBatchNoList') && routeQuery.value.qcFormTemplateId == '3220a181-4a62-40a5-a9f4-f3e73a028c48') {
       let datas = window.sessionStorage.getItem('checkedassemblyBatchNoList')||''
        checkedassemblyBatchNoList.value = JSON.parse(datas)
    } else {
        sessionStorage.removeItem('checkedassemblyBatchNoList')
    }
    getDefaultLoginPersonAndTeam('');  //获取当前登录人姓名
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
let actionUrl = ref('')  //获取当前浏览器地址
let imguploadindex = ref('')
// 表单
let routeQuery :any= ref({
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
function guolv(item: any) {
    let items = item.split('/')
    return items[0] + '/' + items[1]
}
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
// 获取当前登录人姓名
async function getDefaultLoginPersonAndTeam(params:any) {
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

// 删除文件事件
const beforedelete = (file:any, index:any) => {
    del_images(file.id, index)
    return true;
};
// 图片上传前
const beforeRead = (file:any) => {
    //   if (file.type !== 'image/jpeg') {
    //     ElMessage.error('请上传 jpg 格式图片');return
    //     return false;
    //   }
    return true;
};
// 删除图片
async function del_images(id:any, index:any) {
    let res = await $del('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + id)
    if (res) {
        qcItemVoList.value.forEach((item: any, in1: any) => {
            item.qcItems.forEach((items: any, in2: any) => {
                items.defaultValue.forEach((item3: any, in3: any) => {
                    if (item3 == id) {
                        items.defaultValue.splice(in3, 1)
                    }
                })
            })
        })
    }
}
// 图片上传中
const afterRead = (file:any) => {
    uploadimg(file)
};
// 获取图片上传的index
function getindex(e:any, index0:any) {
    imguploadindex.value = e
    qcItemVoListindex.value = index0
}
// 上传图片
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
        }).then(function (res:any) { //请求成功
            loadingInstance.close();
            if (res.data) {
                ElMessage.success('图片上传成功');
                let item = qcItemVoList.value[qcItemVoListindex.value].qcItems[imguploadindex.value]
                let datas = [{ id: res.data, url: 'http://' + actionUrl.value + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + res.data, isImage: true }]
                if (item.defaultValue && item.defaultValue.length > 0) {
                    item.defaultValue = item.defaultValue.concat([res.data])
                    item.fileList = item.fileList.concat(datas)
                } else {
                    item.defaultValue = [res.data]
                    item.fileList = datas
                }

            }
        })
}
// 获取签名数据
async function getsignatureList() {
    let data = {
        datalist: [{ name: 'weldQcTaskid', value: routeQuery.value.id }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcperformdocument_frm/extension/filter', utils.axiosdata(data))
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

// 输入名称 弹窗确定事件 
async function submitchange() {
    if (!username.value) {
        ElMessage.error('请输入检查人姓名'); return
    }
    if (username.value.length < 2) {
        ElMessage.error('检查人姓名最少输入两个字'); return
    }
    // if(!signature_image.value){
    //     ElMessage.error('请点击去签名！');return
    // }
    let  dataChange:any[]= []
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
        signature.value = false
        ElMessage.success('保存成功！');
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcPerformDocument', {
            id: signatureList.value.length > 0 ? signatureList.value[0].id : '',
            qcAttachment: signature_image.value,
            weldQcTaskid: routeQuery.value.id,
            userCode: username.value
        })
        if (!res) {
            getsignatureList()
        }
    }


}
// 签名关闭弹窗事件
function bindCloseFlag() {
    signature.value = true
    Signature.value = false
    // console.log('关闭签名弹窗')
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
    qcItemVoList.value[e].show = !qcItemVoList.value[e].show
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

    Batchnumber.value = true
    setTimeout(() => {
        getassemblyBatchNo()
    }, 100)
}
// 获取人员数据
async function getCompletedList() {
    let data = {
        datalist: [{ name: 'qcRelationId', value: routeQuery.value.id }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter', utils.axiosdata(data))
    returnValue.value = res.returnValue.result
}
// 获取批次号数据
async function getassemblyBatchNo() {
    let data: any = {
        datalist: [
            { name: 'jobNumber', value: routeQuery.value.jobNumber, Compare: 6 },
            { name: 'partDrawingNumber', value: routeQuery.value.partDrawingNumber, Compare: 6 },
            { name: 'qcFormTemplateId', value: routeQuery.value.qcFormTemplateId, Compare: 6 },
        ],
        IsUsePagination: true,
        pageNumber:1,
        pageSize:1000,
        SortConditions: [
            {
                "sortField": "pDrawingNumber",
                "sortType": "Asc"
            },
            {
                "sortField": "assemblyBatchNo",
                "sortType": "Asc"
            }
        ]
    }

    let res = await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', utils.axiosdata(data))
    if (res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((item:any) => {
            item.batchNo = item.pDrawingNumber + '/' + item.assemblyBatchNo + '/' + item.id
        })
        assemblyBatchNoList.value = res.returnValue.result;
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
// 触发动态表单的时候
function dynamicValue_change(e:any) {
    let defaultValueArr:any = []
    if (e.name) {
        for (let i = 0; i < e.defaultValue.length; i++) {
            let item = e.defaultValue[i];
            for (const key in item) {
                if (item.hasOwnProperty(key)) {
                    // 如果有name
                    if (e.name && e.name == key) {
                        defaultValueArr.push(item[key])
                    }

                }
            }
        }
    }

    if (e.referenceNames) {
        let arrlist:any[] = []
        let referenceNames = e.referenceNames.split(',')
        qcItemVoList.value.forEach((item: any) => {
            item.qcItems.forEach((items: any) => {
                referenceNames.forEach((item3: any) => {
                    if (item3 == items.name) {
                        for (let i = 0; i < items.defaultValue.length; i++) {
                            let item2 = items.defaultValue[i];
                            for (const key in item2) {
                                if (item2.hasOwnProperty(key)) {
                                    if (items.resultSetsNum && items.resultSetsNum == item2[key]) {
                                        arrlist.push(item2)
                                    }
                                }
                            }
                        }
                    }
                })
            })
        })

        for (let i = 0; i < arrlist.length; i++) {
            let item2 = arrlist[i];
            for (const key in item2) {
                if (item2.hasOwnProperty(key)) {
                    if (e.name && e.name == key) {
                        defaultValueArr.push(item2[key])
                    }
                }
            }
        }
    }

    if (defaultValueArr.length > 0) {
        e.defaultValue3 = Array.from(new Set(defaultValueArr))
    }
}
// 判断解析json
function safeParse(str) {
  try {
    JSON.parse(str);
    return true;
  } catch (e) {
    return false;
  }
}
// 获取信息模板详情数据
async function getTemplate_detail(id: any) {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/app/' + id)
    // console.log('获取信息模板详情',res);
    if (res.qcGroups.length > 0) {
        res.qcGroups.forEach((item1: any) => {
            item1.show = true
            item1.fileList = []
            item1.qcItems.forEach((item: any) => {
                item.itemValue2 = item.itemValue,
                    item.itemValue = item.itemValue ? item.itemValue.split(",") : [],
                    item.resultSetsNum = item.resultSetsNum;
                if (item.dynamicValue == 1) {
                    if(safeParse(item.defaultValue)){
                                item.defaultValues = item.defaultValue ? JSON.parse(item.defaultValue): [];
                                item.defaultValue = item.defaultValues;
                    }else{
                                item.defaultValues=item.defaultValue?[item.defaultValue]:[]
                                item.defaultValue = item.defaultValues;
                    }
                    // item.defaultValue = item.defaultValue ? JSON.parse(item.defaultValue) : [];
                    item.defaultValue3 = []
                } else {
                    item.defaultValue = item.defaultValue ? item.defaultValue.split(",") : [];
                }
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

//   选择模板事件
function Template_click(id: any) {
    if (!id) {
        qcItemVoList.value = []; return
    }
    getTemplate_detail(id)
}
// 报工
async function submit_save() {
    let reportWorkerIds: Array<{}> = []
    userdata.value.forEach((item: any) => {
        reportWorkerIds.push(item.id)
    })
    let checkedassemblyBatchNoListarrlist:any[] = []
    checkedassemblyBatchNoList2.value.forEach((item:any) => {
        let item1 = item.split('/')
        assemblyBatchNoList.value.forEach((item2:any) => {
            if (item1[item1.length-1] == item2.id) {
                checkedassemblyBatchNoListarrlist.push(item2.id)
            }
        });
    });
    let datas: any = {
        id: checkedassemblyBatchNoListarrlist.length == 0 ? routeQuery.value.id : checkedassemblyBatchNoListarrlist.join(','), //普通质检任务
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
            if (item.dynamicValue == 1) {
                item.defaultValue2 = [item.resultSetsNum];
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
    if (routeQuery.value.isreturn === 'true') {
        window.localStorage.setItem('Qualitytesting_ZLJC', 'true')
        sessionStorage.removeItem('qcFormTemplateId')
        // 路由映射表（后续加 104、105 直接在这里加）
        const routeMap = {
        101: '/HotFurnaceBatch101',
        102: '/HotFurnaceBatch102',
        103: '/HotFurnaceBatch103'
        }
        // 获取标识
        const flag = sessionStorage.getItem('luciflag')
        const path = routeMap[flag]
        if (path) {
            window.history.replaceState( null,'',window.origin + '/hqy/mobile/vue2/index.html#' + path)
            window.location.reload() // 刷新页面
        }
       
    } else if (routeQuery.value.waterpressure === 'true') {
        sessionStorage.removeItem('qcFormTemplateId')
        const routeMap = {101: '/shuiya101',102: '/shuiya102',103: '/shuiya'}
        const flag = sessionStorage.getItem('luciflag')
        const path = routeMap[flag]
        if (path) {
            window.history.replaceState( null, '', window.origin + '/lxd/mobile/inner/index.html#' + path)
            window.location.reload() // 比 go(0) 更语义化
            return
        }
       
    } else {
        let arr = [routeQuery.value.assemblyBatchNo]
        checkedassemblyBatchNoList.value = checkedassemblyBatchNoList.value.concat(arr)
        window.sessionStorage.setItem('checkedassemblyBatchNoList', JSON.stringify(checkedassemblyBatchNoList.value))
        let qcFormTemplateId = window.sessionStorage.getItem('qcFormTemplateId')
        if (qcFormTemplateId) {
            if (qcFormTemplateId == 'f2d3fec3-affe-4d2c-a434-eb0863f017a9') {
                window.sessionStorage.setItem('qcFormTemplateId', '3220a181-4a62-40a5-a9f4-f3e73a028c48')
                window.sessionStorage.setItem('partDrawingNumber', routeQuery.value.partDrawingNumber)
                window.sessionStorage.setItem('jobNumber', routeQuery.value.jobNumber)
            } else {
                sessionStorage.removeItem('checkedassemblyBatchNoList')
            }
        } else {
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
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter', utils.axiosdata(data))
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
            signature.value = true
        } else {
           
            let  dataChange:any[]= []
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
                ElMessage.success('保存成功！');
            }

        }
        return
    }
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


.header-search {
    padding-bottom: 10px;
}
</style>