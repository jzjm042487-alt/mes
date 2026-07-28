<template>
    <div class="body-bg fx-col"  element-loading-text="加载中...">
        <!-- 主体列表 -->
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <div v-if="queryBgmxByOrderidList.length>0">表单记录，共有{{queryBgmxByOrderidList.length}}条数据</div>
                    <ListCard :Data="queryBgmxByOrderidList" :field-conf="BgmxfieldConf" :column="2">
                        <template #default="{ row }">
                             <button class="btn bgcolor" style="margin-right: 10px;margin-bottom: 10px;"
                                @click.stop="material_change(row, 3)">审批</button>
                            <button class="btn bgcolor" style="margin-right: 10px;margin-bottom: 10px;"
                                @click.stop="material_change(row, 1)">编辑</button>
                            <button class="btn bgcolor" style="margin-bottom: 10px;"
                                @click.stop="material_change(row, 2)">删除</button>
                        </template>
                    </ListCard>
                </div>
            </div>
        </main>
      

    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { ElMessage, ElMessageBox } from 'element-plus'
const router = useRouter();
const route = useRoute();

onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        routeQuery.value=params
        get_queryQcGroupItemdetail(params)
    }
})


// =========== 1.头部搜索 ===========
// 提交审批
async function addQcTaskApproval(id: any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/addQcTaskApproval',{id:id})
     if (res.status == 200) {
       ElMessage.error(res.info||"审批提交成功");
     } else {
       ElMessage.error(res.info||"审批提交失败");
     }
}
// 删除质检记录
async function detectrecord(id: any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/typeIn/withdraw',[id])
    if (!res) {
        ElMessage.success('删除成功');
        queryBgmxByOrderidList.value.forEach((item:any,index:any)=>{
            if(id==item.id){
                queryBgmxByOrderidList.value.splice(index,1)
            }
        })
    } else {
        ElMessage.error(res.info);
    }
}
// 参数封装方法 焊缝明细参数
function axiosdata(e: any) {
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
// 1编辑 2删除 3审批 事件
function material_change(row:any,type:any){
    if(type==1){
        row.datas=routeQuery.value
        row.title='编辑'
        router.push({ name: 'Qualityinspection_execution106', state: { params: JSON.stringify(row) } })
    }else if(type==2){
        ElMessageBox.confirm('确定要删除吗？', '温馨提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
        }).then(() => {
            detectrecord(row.id)
        }).catch(() => { })
    }else{
         ElMessageBox.confirm('确定要提交审批吗？', '温馨提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
        }).then(() => {
            addQcTaskApproval(row.id)
        }).catch(() => { })
    }
}


// 获取质检记录
async function get_queryQcGroupItemdetail(row: any) {
    let datas: any = {
        datalist: [{ name: "dispatchOrderId", value: row.id }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', axiosdata(datas))
    if (res.returnValue.result && res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((item: any) => {
            item.createdOn = item.momCreateEdit.createdOn
            item.createdBy = item.momCreateEdit.createdBy
            item.lastChangedOn = item.momCreateEdit.lastChangedOn
            item.lastChangedBy = item.momCreateEdit.lastChangedBy
        })
        queryBgmxByOrderidList.value = res.returnValue.result
    }
}




// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
let routeQuery = ref({
})//上一个页面的传参
// 报工记录数据
let queryBgmxByOrderidList = ref<listType[]>([])
let BgmxfieldConf = [{
    label: '是否归档:',
    prop: 'generateQcReport',
    format: (val: string) => {
        if (val == '0') {
            return '未归档'
        } else if (val == '1') {
            return '已归档'
        }
    }
},
{
    label: '表单名称:',
    prop: 'qcFormTemplateName'
},
{
    label: '录入时间:',
    span: '2',
    prop: 'createdOn'
},
{
    label: '录入人:',
    span: '2',
    prop: 'createdBy'
},
{
    label: '更新时间:',
    span: '2',
    prop: 'typeInDate'
},
{
    label: '更新人:',
    span: '2',
    prop: 'lastChangedBy'
},
]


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

.load-text {
    padding: 50px 5px 100px 5px;
}
</style>