<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <!-- 主体列表 -->
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
                        <el-col>
                            <div style="display: flex;flex-wrap: wrap;">
                                <div class="headerview">
                                    <el-input size="default" clearable style="width: 98%;" v-model="search.jobNumber"
                                        @keyup.enter="loadData(1)" placeholder="工号">
                                    </el-input>
                                </div>
                                <div class="headerview">
                                    <el-input size="default" clearable style="width: 98%;"
                                        v-model="search.partsDrawingNumber" @keyup.enter="loadData(1)"
                                        placeholder="部件图号">
                                    </el-input>
                                </div>
                                <div class="headerview" style="width: 100%;">
                                    <el-input size="default" clearable style="width: 98%;"
                                        v-model="search.componentDrawingNumber" @keyup.enter="loadData(1)"
                                        placeholder="零件图号">
                                        <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                                <Search />
                                            </el-icon></template>
                                    </el-input>
                                </div>
                            </div>
                        </el-col>
                    </el-row>
                    <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
                        <template #default="{ row }">
                            <button class="btn bgcolor" v-if="row.kxf > 0"
                                style="margin-right: 10px;margin-bottom: 10px;" @click.stop="goTask(row)">报工</button>
                        </template>
                    </ListCard>
                </div>
            </div>
        </main>
        <!-- 补报 -->
        <el-drawer v-model="drawer" title="补报" :close-on-click-modal="false" :with-header="false" direction="btt"
            size="45%">
            <div>补报</div>
            <div style="padding: 30px 0;">
                <span style="color: red;">*</span> 补报数量：
                <el-input size="default" clearable style="width: 78%;" v-model.number="reportNum" placeholder="补报数量">
                </el-input>
            </div>
            <div class="flex" style="position: absolute;bottom: 30px;left: 0;width: 100%;">
                <el-button style="width: 30%;" @click="cancelClick">取消</el-button>
                <el-button style="width: 30%;" type="primary" @click="confirmClick">确定补报</el-button>
            </div>
        </el-drawer>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post, $get } from '@/utils/request'
import utils from "@/utils/utils.ts"
import { ElMessage, ElMessageBox } from 'element-plus'
onMounted(() => {
    document.title = '弯管补报'
    loadData(1)
})
// =========== 1.头部搜索 ===========
let drawer = ref(false);
let handelrowdata :any= ref({}); //当前行的数据
let reportNum:any = ref('')  //补报数量
let loading = ref(false);
// 查询
let search = ref<any>({
    jobNumber: '',  //工号
    partsDrawingNumber: '',  //部件图号
    componentDrawingNumber: '' //零件图号
})
interface listType {
    [x: string]: any,
}
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf = [{
    label: '工号:',
    prop: 'jobNumber'
}, {
    label: '部件号:',
    prop: 'partsDrawingNumber'
}, {
    label: '零件图号:',
    prop: 'componentDrawingNumber'
}, {
    label: '连续管段:',
    prop: 'lxdh'
}, {
    label: '弯曲半径:',
    prop: 'bj'
},
{
    label: '需求数量:',
    prop: 'qty'
}, {
    label: '完成数量:',
    prop: 'finishNum'
}, {
    label: '管子长度:',
    prop: 'blankingLength'
}, {
    label: '报工人:',
    prop: 'jhReporter'
}, {
    label: '报工时间:',
    prop: 'jhReportTime'
},
]
// 加载数据
async function loadData(e: any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/getReplenishElbowComponent', search.value)
    if (res && res.length > 0) {
        res.forEach((item: any) => {
            item.finishNum = item.finishNum || 0
            if (item.jhReportTime) {
                item.jhReportTime = utils.datachange(item.jhReportTime, '')
            }
            item.kxf = item.qty - item.finishNum
        });
    }
    listData.value = res || []
}
// 补报弹窗取消
function cancelClick() {
    reportNum.value = ''
    drawer.value = false
}
// 确认补报
async function confirmClick() {
    if (reportNum.value < 1) {
        ElMessage.error({ message: '请输入补报数量', }); return
    }
    if (reportNum.value > handelrowdata.value.kxf) {
        ElMessage.error({ message: '补报数量不能大于' + handelrowdata.value.kxf }); return
    }
    let datas={
        elbowComponentReplenish:[{
            id:handelrowdata.value.id,
            reportNum:reportNum.value
        }]
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/replenishElbowComponent', datas)
    if(!res){
        ElMessage.success({ message: '补报提交成功！', });
        cancelClick()
        setTimeout(() => {
            loadData('');
        }, 500);
    }
}

// 点击卡片
function goTask(obj: any) {
    handelrowdata.value = obj
    reportNum.value = obj.kxf
    drawer.value = true
}

</script>

<style scoped>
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