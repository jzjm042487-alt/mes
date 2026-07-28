<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main>
            <div class="menu_view">
              <div class="menu" v-for="(item,index) in menu_data" :key="index" @click="cardClick(item,index)">
                <el-icon size="25"><TrendCharts /></el-icon>
                  <div>{{item.name}}</div>
              </div>
            </div>
        </main>

    </div>
</template>
  
<script setup lang="ts">
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
const router = useRouter();
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
/* 2.变量声明 */
let loading = ref(false);
let menu_data = ref<listType[]>([]);

// 点击卡片
function cardClick(obj: object, index: any) {
    window.sessionStorage.setItem('status_type',index)
    if(index==0){
        router.push({ name: 'Pipebending_team_planList', state: {  }})
    }else if(index==1){
        router.push({ name: 'Reporting_for_work', state: {  }})
    }else{
         router.push({ name: 'bentpipe_bubao', state: {  }})
    }
  

}
/* 5.默认执行函数 */
onMounted(() => {
    menu_data.value=[{name:'弯管报工'},{name:'弯管无计划报工'},{name:'弯管补报'}]
    document.title='弯管报工'
})

</script>
  
<style scoped>
.menu_view>.menu{
    width: 33%;
    text-align: center;
    margin-top: 10px;
    font-size: 15px;
}
.menu_view{
    width:96%;
    margin:auto;
    display:flex;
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

.serchbox {
    padding: 5px;
}
</style>