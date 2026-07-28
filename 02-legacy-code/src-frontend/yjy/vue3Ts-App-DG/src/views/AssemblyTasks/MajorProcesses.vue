<template>
    <div class="fx-col" style="height: 100%;background-color: #fff">
        <main class="parent">
            <el-descriptions :column="2" class="minbox">
                <el-descriptions-item min-width="130px" label="工号:">{{ clickdata.momjobnumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.mompartsdrawingnumber }}</el-descriptions-item>
                <el-descriptions-item :span="2" label="零件名称:">{{ clickdata.compname }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.drawing }}</el-descriptions-item>
                <el-descriptions-item label="配件齐套:">{{ }}
                </el-descriptions-item>
                <el-descriptions-item label="计划日期:">{{ clickdata.begindate ?
                    clickdata.begindate.substring(0, 10) : '' }}</el-descriptions-item>
                <el-descriptions-item label="班组:">{{ clickdata.momteamname }}
                </el-descriptions-item>
                <el-descriptions-item label="">
                    <div style="width:100%;display: flex;justify-content: center;">
                        <button style="margin-left: 10px;" class="btn  bgcolor" @click.stop="seeLJlist">查看零件</button>
                    </div>
                </el-descriptions-item>
            </el-descriptions>
            <!-- 卡片列表 -->
            <ListCard :Data="listData" :field-conf="fieldConf" @click-card="cardClick" :column=2></ListCard>
        </main>

    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { ref, onMounted } from "vue";
import { $post } from '@/utils/request'
import { ElMessage } from 'element-plus'
let clickdata: any = ref({});
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 卡片列表
let listData = ref<listType[]>([]);//卡片
const router = useRouter();
let fieldConf = [{//卡片显示字段 {
    label: '工序:',
    prop: 'momprocessname',
    span: 1
}, {
    label: '完成进度:',
    prop: 'momby2',
    span: 1,
    format: (val: string) => val + '%'
},]

onMounted(() => {
    document.title = '管屏焊接'
    //获取上一页传过来的值
    const params = JSON.parse(history.state.params);
    clickdata.value = params
    findGpOrderProcessList()
})

async function findGpOrderProcessList() {
    window.sessionStorage.setItem('tubepanellv',clickdata.value.tubepanellv)
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findGpOrderProcessList', {
        id: clickdata.value.id,
        tubepanellv: clickdata.value.tubepanellv
    },)
    if (res.code == 200) {
        listData.value = res.data
    } else {
        return ElMessage({
            message: res.msg,
            type: 'error',

        })
    }
}
async function seeLJlist() {
    router.push({
        name: 'PartsDetails', state: { params: JSON.stringify(clickdata.value) }
    })
}
// 点击卡片
function cardClick(obj: object, index: any) {
    router.push({
        name: 'JobTasks', state: { DGXdata: JSON.stringify(obj), params: JSON.stringify(clickdata.value) }
    })

}
/* 4.功能按钮函数 */
// 点击头部返回
// function goBack() {
//     router.back();
// }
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

.minbox {
    padding: 10px;
}

.box {
    position: fixed;
    bottom: 10px;
    width: 100%;
    height: 40px;
    z-index: 100000;
}
</style>