
<template>
    <div class="fx-col" style="height: 100%;background-color: #fff;overflow:auto">
        <!-- <iframe :src="fileUrl" id="iframeBox" ref="iframeRef" frameborder="0" style="width: 100%; height: 100vh" ></iframe> -->
        <PdfViewer :src="fileUrl" />
   </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted, ref, } from "vue";
import PdfViewer from '@/components/PdfViewer.vue';
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}


// sop列表弹窗
let soppopup=ref(false)
let sopList=ref<listType[]>([]);
let sopcolumns=[ {
    label:'SOP名称',
    align:'center',
    prop:'sopName',
   },{
    label:'文件名称',
    align:'center',
    prop:'fileName',
   },{
    label:'操作',
    align:'center',
    width: '85px',
    slot:'action'
   }];
   let fileUrl=ref('');


onMounted(() => {
    //获取上一页传过来的值
    if(history.state.params){
        const params = JSON.parse(history.state.params);
        // clickdata.value = params
         document.title =params.sopName
        // http://112.132.1.147:15066/profile/upload/2024/06/25/111111111111111_20240625094010A003.pdf
        fileUrl.value='http://'+location.host+'/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/'+params.attachmentId
        console.log(fileUrl.value)
    }
    
    })  

  


</script>
<style scoped>

</style>