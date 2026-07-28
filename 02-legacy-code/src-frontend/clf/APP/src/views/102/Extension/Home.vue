<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5" class="serchbox">
                        <el-col :span="12">
                            <el-input size="default" v-model="search.momjobnumber" @keyup.enter="loadData(1)" placeholder="工作号"
                                style="padding-bottom: 5px;">
                            </el-input>
                            <el-input size="default" v-model="search.mompartsdrawingnumber" @keyup.enter="loadData(1)"
                                placeholder="部件图号">
                            </el-input>
                        </el-col>
                        <el-col :span="12">
                            <el-select ref="selectblur" style="margin-bottom: 5px;width:100%" v-model="search.momstatus" multiple
                                @change="loadData(1)" clearable placeholder="状态">
                                <el-option label="未开始" value="0">
                                </el-option>
                                <el-option label="生产中" value="1">
                                </el-option>
                                <el-option label="已完工" value="2">
                                </el-option>
                            </el-select>
                            <el-select style="margin-bottom: 5px;width:100%" v-model="search.momlinename" @change="loadData(1)" clearable
                                placeholder="工位">
                                <el-option v-for="(item, index) in lineList" :key="index + 'A'" :label="item.momlinename"
                                    :value="item.momlinename">
                                </el-option>
                            </el-select>
                            <!-- <div style="display: flex;justify-content: flex-end;"><el-button type="primary" @click="loadData" icon="Search">搜索</el-button></div> -->
                        </el-col>
                    </el-row>
                    <div style="display: flex;justify-content:space-between;padding-bottom: 10px;">
                        <span></span>
                        <el-pagination style="margin:5px 10px -5px !important" small background layout="total,prev, pager, next"
                            :total="totality" @current-change="(value: number) => currentnumber(value)"
                            v-model:current-page="currentPage" class="mt-4"> </el-pagination>
                    </div>
                       <!-- 卡片列表 -->
                    <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass" @load-data="setCardData"
                        @click-card="cardClick" :column=2>
                    </ListCard>
                </div>
            </div>
        </main>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import { ElMessage } from 'element-plus'
import ListCard from "@/components/listCard.vue";
import { $post, $get } from '@/utils/request'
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
    momjobnumber: '',  //工号
    mompartsdrawingnumber: '',  //部件图号
    momstatus: ['0', '1'],  //状态
    mommachineweldtype: '1',  //手氩
    momlinename: '',
})
// 卡片列表
let listData1 = ref<listType[]>([]);
let lineList = ref<listType[]>([]);   //工位下拉数据
// 卡片字段
let fieldConf = [{
    label: '工号:',
    prop: 'momjobnumber',
},
{
    label: '部件图号:',
    prop: 'mompartsdrawingnumber',
},
{
    label: '零件图号:',
    prop: 'momcomponentdrawingno',
},
{
    label: '焊接方向:',
    prop: 'momweldtype',
    format: (val: string) => {
        if (val == '0') {
            return '正焊'
        } else if (val == '1') {
            return '反焊'
        }
    }
    // format: (val: string) => val.substring(0, 16)
}, {
    label: '元件图号:',
    prop: 'jhno',
    format: (val: string) => val ? val : '-'
},
{
    label: '工位:',
    prop: 'momlinename',
    span: 2
},
{
    label: "计划数:",
    prop: "momplanquantity",
},
{
    label: "完成数:",
    prop: "momcompletequantity",
  },
{
    label: "补报标识:",
    prop: "momrepairweld",
    html: (val: any) => val === "1"? "<span style='color:red'>是</span>" :"否",
    span: 2
},
{
    label: "管段号:",
    prop: "momnos",
    span: 2
},

]
/* 3.事件函数 */
// 查询工位数据
async function get_line() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findProductionLineInfoList', {})
    lineList.value = res.data
}
// 查询、加载
async function loadData(e:any) {
    if(e==1){currentPage.value=1}
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findExtensionPlanList' + '/' + 10 + "/" + currentPage.value, {
        ...search, momstatus: search.momstatus.toString()
    })
    selectblur.value.blur()
    if (res.code == 200) {
        listData1.value = res.data||[]
        totality.value = res.totality
    } else {
        listData1.value = []
        totality.value = 0
         ElMessage({ message: res.msg, type: 'error' });
    }
}
// 加载更多
function setCardData(cb: Function) {
    cb && cb();
}
/* 4.功能按钮函数 */
//分页切换加载
function currentnumber(e: number) {
    currentPage.value = e;
    loadData('');     //获取列表
}
// 点击卡片
function cardClick(obj: object, index: any) {
    window.sessionStorage.setItem('searchdata', JSON.stringify(search))
    router.push({
        name: 'Extensiondetail', state: { params: JSON.stringify(obj) }
    })
}
/* 5.默认执行函数 */
onMounted(() => {
    document.title = '接长执行(手氩102)'
    let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search, datas);
    sessionStorage.removeItem('searchdata')
    loadData('');   //获取列表
    get_line();     //获取工位数据
})
function cardClass(item: any) {
    if (item.momExecutionStatus == 0) {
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