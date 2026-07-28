<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main>
            <!-- 卡片列表 -->
            <ListCard :Data="listData" :field-conf="fieldConf" :column=3>
            </ListCard>
        </main>
    </div>
</template>
<script setup lang="ts">
import { ref, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let loading = ref(false);

// 卡片列表
let listData = ref<listType[]>([]);
let clickdata: any = ref({});
// 卡片字段
let fieldConf = [{
    label: '状态:',
    prop: 'productionstatus',
    format: (val: string) => {
        if (val == '0') {
            return '未开始'
        } else if (val == '1') {
            return '生产中'

        } else if (val == '2') {
            return '已完成'
        }

    }
}, {
    label: '数量:',
    prop: 'qty',
    span:1
}, {
    label: '完成数量:',
    prop: 'finishqty',
    span:1

},{
    label: '零件图号:',
    prop: 'mompartsdrawingnumber',
    span:2
},{
    label: '批次号:',
    prop: 'batchno',
    span:1
},  {
    label: '零件名称:',
    prop: 'compname',
    span:3
},]


/* 4.功能按钮函数 */
// 点击头部返回
// function goBack() {
//     router.back();
// }
async function loadData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryNextComponentBatchOrder', {
        partorderplanid: clickdata.value.partorderplanid,
        componentgid: clickdata.value.componentgid
    },)
    if (res.code == 200) {
        listData.value = res.data
    }
}


/* 5.默认执行函数 */
onMounted(() => {
    document.title='零件明细'
    //获取上一页传过来的值
    const params = JSON.parse(history.state.params);
    clickdata.value = params
    loadData();
})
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
</style>