<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <!-- 主体列表 -->
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <!-- 搜索 -->
                    <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
                        <el-col>
                            <div style="display: flex;flex-wrap: wrap;padding-bottom: 10px">
                                <div class="headerview">
                                     <el-select style="width: 98%;" v-model="search.jobnumber" filterable
                                        @change="JobnumberList_change" clearable placeholder="工号">
                                        <el-option v-for="(item, index) in JobnumberList" :key="index" :label="item.momjobnumber" :value="item.momjobnumber"></el-option>
                                    </el-select>
                                </div>
                                <div class="headerview">
                                    <el-select style="width: 98%;" v-model="search.partsdrawingnumber" @change="partsdrawingnumber_change" filterable clearable placeholder="部件图号">
                                        <el-option v-for="(item, index) in queryDrawingnumberByJobnumberList" :key="index" :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber"></el-option>
                                    </el-select>
                                </div>
                                 <div class="headerview">
                                       <el-select style="width: 98%;" @change="loadData(1)"  v-model="search.componentdrawingnumber" clearable placeholder="零件图号">
                                        <el-option v-for="(item, index) in queryComponentList" :key="index" :label="item.componentdrawingnumber" :value="item.componentdrawingnumber"></el-option>
                                    </el-select>
                                </div>
                                
                                <div class="headerview" style="width:50%">
                                    <el-input size="default" v-model="search.processserialnumber" @keyup.enter="loadData(1)"
                                        placeholder="工序序号">
                                        <!-- <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                                <Search />
                                            </el-icon></template> -->
                                    </el-input>
                                </div>
                                  <div class="headerview" style="width:100%">
                                    <el-input size="default" v-model="search.processname" @keyup.enter="loadData(1)"
                                        placeholder="工序名称">
                                        <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                                <Search />
                                            </el-icon></template>
                                    </el-input>
                                </div>
                            </div>
                        </el-col>
                        <el-pagination :total="pagination.total" :pager-count="5" :current-page="pagination.pageNumber"
                            :page-size="pagination.pageSize" @current-change="loadDataclick"
                            layout="total, prev, pager, next ,slot" background size="small"
                            style="margin: 0 0 0 auto;"></el-pagination>
                    </el-row>
                    <ListCard :Data="listData"  :field-conf="fieldConf"  :column="2">
                        <template #default="{ row }" >
                               <div style="width: 100%;" class="fx">
                                  <div style='text-align:left;padding-left:20px;padding-bottom:20px;width: 50%;'>
                                    任务状态: 
                                    <span v-if="row.productionstatus == '1'">执行中</span>
                                    <span v-if="row.productionstatus == '2'">已完工</span>
                                    <el-tag v-if="row.productionstatus == '3'" type="success" effect="dark">已报检</el-tag>
                                    <span v-if="row.productionstatus == '4'">关闭</span>
                                    <span v-if="row.productionstatus == '11'">已暂停</span>
                                    <span v-if="row.productionstatus == '12'">结束</span>
                                </div>
                                <div style="width: 50%;text-align: left;">工序序号：{{ row.processserialnumber }}</div>
                               </div>
                            <button class="btn bgcolor" v-if="row.qcTaskStatus == '0' || row.qcTaskStatus == null"
                                style="margin-right: 10px;margin-bottom: 10px;"
                                @click.stop="item_change(row, 4)">撤回</button>
                            <button class="btn bgcolor" style="margin-right: 10px;margin-bottom: 10px;"
                                @click.stop="item_change(row, 1)">报检</button>
                            <button class="btn bgcolor" style="margin-right: 10px;margin-bottom: 10px;"
                                @click.stop="item_change(row, 2)">报工记录</button>
                            <button class="btn bgcolor" v-if="row.inspectionTime > 1" style="margin-bottom: 10px;"
                                @click.stop="item_change(row, 3)">驳回记录</button>
                        </template>
                    </ListCard>
                </div>
            </div>
        </main>
        <!-- 弹窗等 -->
        <el-drawer v-model="drawer" title="报工记录" :with-header="false" direction="btt" size="85%">
            <template #default>
                <div style="height: 100%;overflow: auto;">
                    <ListCard :Data="queryBgmxByOrderidList" :field-conf="BgmxfieldConf" :column="2">
                    </ListCard>
                </div>
            </template>
        </el-drawer>
        <!-- 驳回记录 -->
        <el-drawer v-model="Reasonforrejection" title="驳回记录" :zIndex="2000" :with-header="false"
            :close-on-click-modal="true" direction="btt" size="70%">
            <template #default>
                <div style="font-size: 16px;padding-bottom: 10px;">驳回记录</div>
                <div style="height: 94%;overflow: auto;">
                    <div class="physicalInspection" v-for="(item, index) in ReasonforrejectionList" :key="index">
                        <div class="fx">
                            <div style="width:50%">驳回次数：{{ item.inspectionTime }}</div>
                            <div style="width:50%">是否撤回：
                                <el-tag v-if="item.momiswithdraw == '0' || item.momiswithdraw == null" type="danger"
                                    effect="dark">否</el-tag>
                                <el-tag v-if="item.momiswithdraw == '1'" type="success" effect="dark">是</el-tag>
                            </div>
                        </div>
                        <div>驳回时间：{{ item.create_date }}</div>
                        <div>驳回原因：{{ item.rejectReason || '-' }}</div>
                        <div v-if="item.fileList.length > 0">驳回图片：
                            <van-uploader v-model="item.fileList" :max-count="1" :deletable="false"
                                preview-size="3rem" />
                        </div>
                        <!-- <div style="display: flex; justify-content: center;" v-if="item.momiswithdraw != 1&&ReasonforrejectionList.length-1==index">
                        <el-button type="primary" @click="withdrawRejectInspection(item)">撤回</el-button>
                    </div> -->

                    </div>
                </div>
            </template>
        </el-drawer>
        <!-- 撤回 -->
        <el-drawer v-model="withdrawpopup" title="撤回" :close-on-click-modal="false" :with-header="false" direction="btt"
            size="65%">
            <template #default>
                <div style="height: 100%;overflow: auto;">
                    <div style="font-size: 16px;padding-bottom: 10px;">撤回</div>
                    <div class="fx">
                        <span>撤回原因：</span>
                        <el-input size="default" :rows="2" type="textarea" style="width: 80%;" clearable
                            v-model="rejectreason" placeholder="撤回原因"></el-input>
                    </div>
                    <div class="flex" style="padding-top: 100px;">
                        <el-button type="primary" style="width: 30%;" @click="withdrawpopup = false">取消</el-button>
                        <el-button type="primary" style="width: 30%;" @click="rejectreason_change">确定</el-button>
                    </div>
                </div>
            </template>
        </el-drawer>
         <!-- 报检 -->
        <el-drawer v-model="updateOrder" title="报检" :close-on-click-modal="false" :with-header="false" direction="btt"
            size="65%">
            <template #default>
                <div style="height: 100%;overflow: auto;">
                    <div style="font-size: 16px;padding-bottom: 10px;">报检</div>
                    <div class="fx">
                        <span>报检备注：</span>
                        <el-input size="default" :rows="3" type="textarea" style="width: 80%;" clearable
                            v-model="inspectionRemark" placeholder="报检备注"></el-input>
                    </div>
                    <div class="flex" style="padding-top: 100px;">
                        <el-button type="primary" style="width: 30%;" @click="updateOrder = false">取消</el-button>
                        <el-button type="primary" style="width: 30%;" @click="item_change('',5)">确定</el-button>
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
import { $post } from '@/utils/request'
import { ElMessage, ElMessageBox } from 'element-plus'
onMounted(() => {
    document.title = '完工报检'
    // 获取其他页面传过来的筛选条件
    let params = {};
    params = route.query
    loadData(1)
    get_queryJobnumberList()
  
})
// 部件图号选择事件
function partsdrawingnumber_change(e:any){
    if(e){
        let id=''
        queryDrawingnumberByJobnumberList.value.forEach((item:any)=>{
            if(item.mompartsdrawingnumber==e){
                id=item.id
            }
        })
        get_queryComponentList(id)
    }else{
        search.value.componentdrawingnumber=''
        queryComponentList.value=[]
    }
}
// 工号选择事件
function JobnumberList_change(e:any){
    search.value.partsdrawingnumber=''
        search.value.componentdrawingnumber=''
        queryDrawingnumberByJobnumberList.value=[]
        queryComponentList.value=[]
    if(e){
        get_queryDrawingnumberByJobnumber(e)
    }else{
        loadData(1)
    }
}
// 根据id获取零件图号下拉数据
async function get_queryComponentList(id:any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryComponentList', {
        id:id,
    },false)
    if (res.status == 200) {
        queryComponentList.value = res.data || []
    } else {
        queryComponentList.value = []
        ElMessage.error(res.info);
    }
}
// 获取部件图号下拉数据
async function get_queryDrawingnumberByJobnumber(momjobnumber:any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryDrawingnumberByJobnumber', {
        momjobnumber:momjobnumber,
    },false)
    if (res.status == 200) {
        if(res.data && res.data.length>0){
            const uniqueArr = res.data.filter(
  (item, index) => res.data.findIndex(obj => obj.mompartsdrawingnumber === item.mompartsdrawingnumber) === index
);
             queryDrawingnumberByJobnumberList.value = uniqueArr
        }else{
             queryDrawingnumberByJobnumberList.value =[]
        }
       
    } else {
        queryDrawingnumberByJobnumberList.value = []
        ElMessage.error(res.info);
    }
}
// 获取工号下拉数据
async function get_queryJobnumberList() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryJobnumberList', {
        momjobnumber:'',
        startpage:1,
        limitlength:300
    },false)
    if (res.status == 200) {
        JobnumberList.value = res.data || []
    } else {
        JobnumberList.value = []
        ElMessage.error(res.info);
    }
}
// 撤回确定按钮
async function rejectreason_change() {
    let item=handleRowClickdata.value
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/addWithdrawInspectionApproval', {
       "jobnumber": item.jobnumber,
       "orderdetailid":item.detailid,
        "partorderplanid": item.partorderplanid,
        "partsdrawingname": item.partsdrawingname,
        "partsdrawingnumber": item.partsdrawingnumber,
        "dispatchingorderid": item.id,
        "componentdrawingnumber": item.componentdrawingnumber,
        "componentdrawingname": item.componentdrawingname,
        "mrl": item.mrl,
        "processinfo": item.processinfo,
        "len": item.len,
        "specification": item.specification,
        "projectname": item.projectname,
        "rejectreason":rejectreason.value
    })
    if (res.status == 200) {
        ElMessage.success('撤回提交成功');
        withdrawpopup.value=false
        setTimeout(() => {
            loadData(1)
        }, 500);
    } else {
        ElMessage.error(res.info);
    }
}

// 查询驳回记录
async function queryRejectInspectionList() {
    ReasonforrejectionList.value = []
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryRejectInspectionList', { 
        "orderid": handleRowClickdata.value.id,
        "orderdetailid":handleRowClickdata.value.detailid
     })
    if (res.status == 200) {
        if (res.data && res.data.length > 0) {
            let imagesUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/'
            res.data.forEach((item: any) => {
                item.fileList = []
                if (item.attachmentId) {
                    item.attachmentId = item.attachmentId.split(',')
                    item.attachmentId.forEach((item2:any) => {
                        item.fileList.push({
                            id: item2,
                            url: imagesUrl + item2,
                            isImage: true
                        })
                    });
                } else {
                    item.fileList = []
                }
            })
        }
        ReasonforrejectionList.value = res.data
    } else {
        ElMessage.error(res.info);
    }
}
// 获取报工记录
async function queryBgmxByOrderid(id: any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryBgmxByOrderid', { id: id })
    if (res.status == 200) {
        queryBgmxByOrderidList.value = res.data || []
    } else {
        queryBgmxByOrderidList.value = []
        ElMessage.error(res.info);
    }
}
// 执行报检 
async function updateOrderStatus() {
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/updateOrderStatus?orderids=" + handleRowClickdata.value.detailid+'&inspectionRemark='+inspectionRemark.value, {
    })
    if (res.status == 200) {
        ElMessage.success(res.info);
        updateOrder.value=false
        setTimeout(() => {
            loadData(1)
        }, 500);
    } else {
        ElMessage.error(res.info);
    }
}
// 1报检弹窗打开 2报工记录 3驳回记录  4撤回 5执行报检  点击事件
function item_change(row: any, num: any) {
    if(num!=5){
         handleRowClickdata.value = row
    }
    if (num == 1) {
        updateOrder.value = true
    } else if (num == 2) {
        drawer.value = true
        setTimeout(() => {
            queryBgmxByOrderid(row.id)
        }, 100);
    } else if (num == 3) {
        Reasonforrejection.value = true
        queryRejectInspectionList()
    } else if(num==4){
        rejectreason.value=''
        withdrawpopup.value = true
    }else{
          ElMessageBox.confirm('确定要报检吗？', '温馨提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
        }).then(() => {
            updateOrderStatus()
        }).catch(() => { })
    }
}
// 加载数据
async function loadData(e: any) {
    if (e == 1) { pagination.pageNumber = 1 }
    let datas: any = {
        processserialnumber:search.value.processserialnumber,
        searchType: 6,
        jobnumber: search.value.jobnumber, //工号
        partsdrawingnumber: search.value.partsdrawingnumber, //部件图号
        batchno: search.value.batchno,  //批次号
        componentdrawingnumber:search.value.componentdrawingnumber,
        processname: search.value.processname,  //工序名称
        currentPage: pagination.pageNumber,
        pageSize: pagination.pageSize
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderListByConditions', datas)
    if (res.status == 200) {
        listData.value = res.data || []
        pagination.total = res.count
    } else {
        listData.value = []
        ElMessage.error(res.info);
    }

}
function loadDataclick(e: any) {
    pagination.pageNumber = e
    loadData('')
}

let inspectionRemark=ref(''); //报检备注
let updateOrder=ref(false); //报检弹窗
let JobnumberList= ref<listType[]>([]);  //工号下拉数据
let queryDrawingnumberByJobnumberList=ref<listType[]>([]);//部件图号下拉数据 
let queryComponentList=ref<listType[]>([]);  //零件图号下拉数据
const route = useRoute();
let drawer = ref(false);// 侧边弹窗
let withdrawpopup = ref(false)  //撤回弹窗
let rejectreason=ref('')  //撤回原因
interface listType {
    [x: string]: any,
}
let ReasonforrejectionList = ref<listType[]>([])
let Reasonforrejection = ref(false)  //驳回记录弹窗
let handleRowClickdata = ref()
// =========== 1.头部搜索 ===========
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 20,
})
// 查询
let search = ref<any>({
    processserialnumber:'',//工序序号
    jobnumber: '', //工号
    partsdrawingnumber: '', //部件图号
    componentdrawingnumber:'',
    batchno: '',  //批次号
    processname: '',  //工序名称
})
// 报工记录数据
let queryBgmxByOrderidList = ref<listType[]>([])
let BgmxfieldConf = [{
    label: '报工人:',
    prop: 'momusername'
},
{
    label: '报工工时:',
    prop: 'momby10'
},
{
    label: '报工时间:',
    span: '2',
    prop: 'momendtime'
},

]
// 主列表数据
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf = [{
    label: '工作号:',
    prop: 'jobnumber'
}, {
    label: '部件图号:',
    prop: 'partsdrawingnumber'
}, {
    label: '部件名称:',
   
    prop: 'partsdrawingname'
}, {
    label: '零件图号:',
    prop: 'componentdrawingnumber'
},{
    label: '零件名称:',
     span: '2',
    prop: 'componentdrawingname'
}, {
    label: '材质:',
    prop: 'mrl'
}, {
    label: '规格:',
    prop: 'mrl'
}, {
    label: '长度:',
    prop: 'len'
},
{
    label: '合计工时:',
    prop: 'hjgs'
},
{
    label: '报工工时:',
    prop: 'bggs'
},

{
    label: '执行班组:',
    span: '2',
    prop: 'executiveteam'
},
{
    label: '工序信息:',
    span: '2',
    prop: 'processinfo'
},
]


</script>

<style scoped>
.physicalInspection>div {
    padding-bottom: 10px;
}

.physicalInspection {
    text-align: left;
    font-size: 14px;
    padding: 10px;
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