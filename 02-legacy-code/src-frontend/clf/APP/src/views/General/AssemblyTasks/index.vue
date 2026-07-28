<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main>
            <el-row :gutter="5" align="middle" justify="space-around" class="serchbox">
                <el-col :span="12">
                    <el-date-picker style="width: 100%;margin-bottom: 6px;" value-format="YYYY-MM-DD" v-model="search.searchbegindate1" type="date"
                        placeholder="开始日期" />
                    <el-input size="default" v-model="search.momjobnumber" @keyup.enter="loadData" placeholder="工作号"
                        style="padding-bottom: 5px;">
                    </el-input>
                    <el-input size="default" v-model="search.mompartsdrawingnumber" @keyup.enter="loadData" placeholder="部件号">
                    </el-input>

                </el-col>
                <el-col :span="12">
                    <el-date-picker value-format="YYYY-MM-DD" style="width: 100%;margin-bottom: 6px;"
                        v-model="search.searchbegindate2" type="date" placeholder="结束日期">
                    </el-date-picker>
                    <el-select style="width: 100%;margin-bottom: 6px;" multiple v-model="search.productionstatus" placeholder="状态">
                        <el-option label="未开始" :value="0"></el-option>
                      
                        <el-option label="生产中" :value="1">  
                        </el-option>
                        <el-option label="已完成" :value="2"></el-option>
                    </el-select>
                    <el-input size="default" v-model="search.drawing" @keyup.enter="loadData" placeholder="零件图号">
                        <template #append><el-icon @click="loadData" style="color:#409eff ;">
                                <Search />
                            </el-icon></template>
                    </el-input>
                </el-col>
            </el-row>
            <div style="display: flex;justify-content:space-between;">
                <h6 style="padding:13px 10px 0px;"> 共{{ totality }}条 </h6> <el-pagination
                    style="margin:5px 10px -5px !important" small background layout="prev, pager, next" :total="totality"
                    @current-change="(value: number) => currentnumber(value)" v-model:current-page="currentPage"
                    class="mt-4"> </el-pagination>
            </div>
            <!-- 卡片列表 -->
            <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass" @load-data="setCardData"
                @click-card="cardClick" :column=2>
                <template #default="{ row }">
                    <button class="btn  bgcolor" @click.stop="seeLJlist(row)" style="margin-bottom: 10px;">查看零件</button>
                </template>
            </ListCard>
        </main>

    </div>
</template>
  
<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
const router = useRouter();
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
/* 2.变量声明 */
let loading = ref(false);
// 搜索
let search = reactive({
    momjobnumber: '',
    mompartsdrawingnumber: '',
    searchbegindate2: '', searchbegindate1: '', drawing: '', productionstatus: [0,1]
})
// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
    label: '工  号:',
    prop: 'momjobnumber',
}, {  label: '零件号:',
    prop: 'drawing',
   
}, {
   label: '部件图号:',
    prop: 'mompartsdrawingnumber'
// }, {
//     label: '进度:',
//     prop: 'schedule',
//     format: (val: string) => val + '%'
},{
    label: '班组:',
    prop: 'momteamname',
}, {
    label: '零件名称:',
    prop: 'compname',
    span: 2
},  {
    label: '计划时间:',
    prop: 'begindate',
    format: (val: string) => val.substring(0, 10)
}, { label: '配件齐套:',
    prop: '',
   
}, {
    label: '批次号:',
    prop: 'batchno',
    span: 1
},{
    label: '状态:',
    prop: 'productionstatus',
    span: 1,
    format: (val: string) => {
        if (val == '0') {
            return '未开始'
        } else if (val == '1') {
            return '生产中'
        } else {
            return '已完成'
        }
    }
},]
/* 3.事件函数 */
// 查询、加载
async function loadData() {
    loading.value = true
    // 使用/mock开头的是模拟接口
    let query: any = { ...search }
    query.productionstatus= query.productionstatus.toString()
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryXfComponentBatchOrder/10/' + currentPage.value, {
        ...query
    },)
    if (res.code == 200) {
        listData1.value = res.data
        totality.value = res.totality
    }
    loading.value = false
}
async function seeLJlist(row:object) {
    router.push({
        name: 'PartsDetails', state: { params: JSON.stringify(row) }
    })
}
// 加载更多
function setCardData(cb: Function) {
    cb && cb();
}
/* 4.功能按钮函数 */
//分页切换加载
function currentnumber(e: number) {
    currentPage.value = e;
    loadData();
}
// 点击卡片
function cardClick(obj: object, index: any) {
    router.push({
        name: 'MajorProcesses', state: { params: JSON.stringify(obj) }
    })

}
/* 5.默认执行函数 */
onMounted(() => {
    document.title='装配任务'
    loadData();
})
function cardClass(item: any) {
    if (item.productionstatus == 0) {
        return 'green'
    }
    return ''
}
</script>
  
<style scoped>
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

.serchbox {
    padding: 5px;
}
</style>