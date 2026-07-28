
<template>
<div class="fm-page" v-if="true" id="card-page-containerejza"><div class="fm-page-header" v-if="true" id="card-page-header-containerejza"><fm-navbar v-if="true" title="卡片页面" :leftArrow="true" @click-left="GoBackAndCheckejza"><template #right><fm-popover ref="popover" :offset="{top:0, left:7}"><fm-icon name="other"></fm-icon><template #content><div class="fm-popover-item" v-if="true" @click="LoadAndAddForCardejza"><div class="fm-popover-item-container"><div class="fm-popover-item-content">新增</div></div></div><div class="fm-popover-item" v-if="true" @click="Cancelejza"><div class="fm-popover-item-container"><div class="fm-popover-item-content">取消</div></div></div></template></fm-popover></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="card-page-content-containerejza"><div id="card-page-formejza"><div class="fm-input-wrapper" v-if="true"><fm-input v-model="form.dispatchOrderId_dispatchOrderId_jobNumber.value" :required="false" :readonly="false" :disabled="false" input-align="right" :error-message="form.dispatchOrderId_dispatchOrderId_jobNumber.validationResult && form.dispatchOrderId_dispatchOrderId_jobNumber.validationResult.message" error-message-align="right" type="text" id="form_dispatchOrderId_dispatchOrderId_jobNumber_dispatchOrderDetailejza" placeholder="请输入文本" label="工号"></fm-input></div><div class="fm-input-wrapper" v-if="true"><fm-input v-model="form.dispatchOrderId_dispatchOrderId_partsDrawingNumber.value" :required="false" :readonly="false" :disabled="false" input-align="right" :error-message="form.dispatchOrderId_dispatchOrderId_partsDrawingNumber.validationResult && form.dispatchOrderId_dispatchOrderId_partsDrawingNumber.validationResult.message" error-message-align="right" type="text" id="form_dispatchOrderId_dispatchOrderId_partsDrawingNumber_dispatchOrderDetailejza" placeholder="请输入文本" label="部件图号"></fm-input></div><div class="fm-input-wrapper" v-if="true"><fm-input v-model="form.dispatchOrderId_dispatchOrderId_componentDrawingNumber.value" :required="false" :readonly="false" :disabled="false" input-align="right" :error-message="form.dispatchOrderId_dispatchOrderId_componentDrawingNumber.validationResult && form.dispatchOrderId_dispatchOrderId_componentDrawingNumber.validationResult.message" error-message-align="right" type="text" id="form_dispatchOrderId_dispatchOrderId_componentDrawingNumber_dispatchOrderDetailejza" placeholder="请输入文本" label="零件图号"></fm-input></div></div></div><div class="fm-page-footer" v-if="true" id="card-page-footer-containerejza"><div class="d-flex flex-row" v-if="true" id="card-page-buttongroup-containerejza" style="padding-top: 8px; padding-bottom: 8px; padding-left: 16px; padding-right: 16px;overflow: auto;"><fm-button-group v-if="true" :items="[{&quot;id&quot;:&quot;save-buttonejza&quot;,&quot;appearance&quot;:null,&quot;disable&quot;:false,&quot;iconType&quot;:&quot;s-save-o&quot;,&quot;text&quot;:&quot;保存&quot;,&quot;visible&quot;:true,&quot;click&quot;:Saveejza}]" type="button"></fm-button-group></div></div></div>
</template>
<script>
import {
    recomputable,
    mapBindingStates,
    mapCommandMethods,
    bindListviewExtenderDir,
    bindAttachmentExtenderDir,
    mapProviders,
    LookupMappingService,
    filterData,
    filterMapData,
    beforeCreateByVueAdapter,
    createdByVueAdapter,
    mountedByVueAdapter,
    updatedByVueAdapter,
    beforeUnmountByVueAdapter,
    scrollActivated,
    scrollDeactivated
  } from '@farris/mobile-vue-adapter';
import {CardPageComponentejzaProvider} from "./card-page-componentejza.provider";




export default
{
    name : 'CardPageComponentejzaComponent',
    provide: mapProviders(),
    data(){
        return {
            url:'',
            lang: localStorage.getItem('languageCode') || "zh-CHS"
        };
    },
    computed: {
        ...mapBindingStates(),
    },
    methods:{
        pageLoad(){this.$viewModel.LoadPageForCardejza();},
        ...mapCommandMethods(['LoadPageForCardejza','LoadAndAddForCardejza','LoadAndEditForCardejza','Saveejza','Cancelejza','GoBackAndCheckejza']),
        goBack() { this.url === document.URL && this.$viewModel.GoBackAndCheckejza();},
    },
    components:{
        
        
    },
    beforeCreate(){
        
    // 创建ViewModel
    const viewModelOptions = {
      id: 'card-page-componentejza',
      
      providers: CardPageComponentejzaProvider
    };
    this.$initPage(viewModelOptions);
        
        
        beforeCreateByVueAdapter && beforeCreateByVueAdapter(this);
        // 初始加载数据
        //this.pageLoad();
        //this.$viewModel.load();
    },
    created(){
        this.pageLoad();
        createdByVueAdapter && createdByVueAdapter(this);
    },
    mounted() {
        
        if (window.history && window.history.pushState) {
            this.url = document.URL
            history.pushState(null, null, document.URL);
            window.addEventListener("popstate", this.goBack, false); //false阻止默认事件
        }
        
        this.$nextTick(function () {
            this.$bindComponentExtenders(this.$refs);
        });
        mountedByVueAdapter && mountedByVueAdapter(this);
    },
    updated() {
        this.$bindComponentExtenders(this.$refs);
        updatedByVueAdapter && updatedByVueAdapter(this);
    },
    
    beforeUnmount() {
        
        window.removeEventListener("popstate", this.goBack, false); //false阻止默认事件
        this.$unbindComponentExtenders(this.$refs);
        beforeUnmountByVueAdapter && beforeUnmountByVueAdapter(this);
    }
}
</script>
<style>

</style>
