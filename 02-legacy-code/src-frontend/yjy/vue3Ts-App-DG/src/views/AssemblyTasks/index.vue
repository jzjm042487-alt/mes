<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main>
            <el-row :gutter="5" align="middle" justify="space-around" class="serchbox">
                <el-col :span="24">
                    <el-select ref="selectblur" style="width: 100%;margin-bottom: 6px;" @change="loadData" multiple
                        v-model="search.productionstatus" placeholder="状态">
                        <el-option label="未开工" :value="1"></el-option>

                        <el-option label="已开工" :value="2">
                        </el-option>
                        <el-option label="已完工" :value="3"></el-option>
                    </el-select>
                    <!-- 1: 未开工,2: 已开工,3: 已开工, -->
                </el-col>
                <el-col :span="12">
                    <el-input size="default" v-model="search.momjobnumber" @keyup.enter="loadData" placeholder="工作号"
                        style="padding-bottom: 5px;">
                    </el-input>
                </el-col>
                <el-col :span="12">
                    <el-input size="default" v-model="search.mompartsdrawingnumber" @keyup.enter="loadData"
                        placeholder="部件号">
                        <template #append><el-icon @click="loadData" style="color:#409eff ;">
                                <Search />
                            </el-icon></template>
                    </el-input>
                </el-col>
                <el-col :span="12">
                    <el-date-picker style="width:100%" v-model="search.searchyear" @change="loadData()"
                                type="year" placeholder="年度">
                    </el-date-picker>
                </el-col>
                <el-col :span="12">
                    <el-select ref="searchmonthref" style="width: 100%" clearable @change="loadData" 
                        v-model="search.searchmonth" placeholder="月份">
                        <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                    </el-select>
                </el-col>
            </el-row>
            <!-- 卡片列表 -->
            <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass" @load-data="setCardData"
                @click-card="cardClick" :column=2>
                <!-- <template #default="{ row }">
                    <button class="btn  bgcolor" @click.stop="seeLJlist(row)" style="margin-bottom: 10px;">查看零件</button>
                </template> -->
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
const selectblur = ref()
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
    productionstatus: [1, 2],
    searchyear:'',
    searchmonth:'',
})
// 卡片列表
let listData1 = ref<listType[]>([]);
let monthArr = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
    label: '工  号:',
    prop: 'momjobnumber',
},
{
    label: '部件图号:',
    prop: 'mompartsdrawingnumber'
    // }, {
    //     label: '进度:',
    //     prop: 'schedule',
    //     format: (val: string) => val + '%'
}
    , {
    label: '部件计划数:',
    prop: 'tubepaneltotalnum',
}, {
    label: '工段计划数:',
    prop: 'zpsnumber',
}, {
    label: "已下发数",
    prop: "yxfnumber",
}, {
    label: "已生产数",
    prop: "yscnumber",
},
{
    label: '状态:',
    prop: 'productionstatus',
    span: 1,
    format: (val: string) => {
        if (val == '1') {
            return '未开工'
        } else if (val == '2') {
            return '已开工'
        } else {
            return '已完工'
        }
    }
}, {
    label: "已完成数",
    prop: "ywcnumber",
},
]
/* 3.事件函数 */
// 获取所有月份  当前年 月
function get_month() {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            search.searchyear = data.getTime()
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            search.searchmonth=currentMonth
            data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
            for (var i = 0; i < 12; i++) {
                data.setMonth(data.getMonth() - 1); //每次循环一次 月份值减1
                var m = data.getMonth() + 1;
                m = m;
                dataArr.push(m);
            }
            // 根据月份排序
            dataArr.sort((a, b) => {
                return a - b;
            });
            // 在月份后面拼接 月
            let monthArr2:any[] = []
            dataArr.forEach(item => {
                monthArr2.push({
                    id: item,
                    month: item + '月'
                })
            })
            monthArr.value = monthArr2
        }
// 查询、加载
async function loadData() {
    loading.value = true
    // 使用/mock开头的是模拟接口
    let query: any = { ...search }
    if(query.searchyear){
                var data = new Date(query.searchyear);
                query.searchyear = data.getFullYear()+'';
     }
     if(query.searchmonth){
            query.searchmonth=query.searchmonth+''
     }
    query.productionstatus = query.productionstatus.toString()
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryPartPlanListSCD', {
        ...query
    },)
    selectblur.value.blur()
    loading.value = false
    if (res.code == 200) {
        listData1.value = res.data||[]
        totality.value = res.totality
    }



}
// async function seeLJlist(row: object) {
//     window.sessionStorage.setItem('searchs', JSON.stringify(search))
//     router.push({
//         name: 'PartsDetails', state: { params: JSON.stringify(row) }
//     })
//     window.sessionStorage.removeItem('searchs')
//     window.sessionStorage.removeItem('momjobnumber')
//     window.sessionStorage.removeItem('mompartsdrawingnumber')
// }
// 加载更多
function setCardData(cb: Function) {
    cb && cb();
}
/* 4.功能按钮函数 */

// 点击卡片
function cardClick(obj: any, index: any) {
    window.sessionStorage.setItem('searchs', JSON.stringify(search))
    window.sessionStorage.setItem('momjobnumber', obj.momjobnumber)
    window.sessionStorage.setItem('mompartsdrawingnumber', obj.mompartsdrawingnumber)
    router.push({
        name: 'index2', state: { params: JSON.stringify(obj) }
    })

}
/* 5.默认执行函数 */
onMounted(() => {
    get_month()
    document.title = '装配任务'
    if (window.sessionStorage.getItem('searchs')) {
        let searchdata = JSON.parse(window.sessionStorage.getItem('searchs'))
        search.momjobnumber = searchdata.momjobnumber,
        search.mompartsdrawingnumber = searchdata.mompartsdrawingnumber
        search.productionstatus = searchdata.productionstatus || [1, 2]
    }
    window.sessionStorage.removeItem('searchs')
    window.sessionStorage.removeItem('momjobnumber')
    window.sessionStorage.removeItem('mompartsdrawingnumber')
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