
<template>
<div class="fm-page" v-if="true" id="card-page-container8i7c"><div class="fm-page-header" v-if="true" id="card-page-header-container8i7c"><fm-navbar v-if="true" :title="'弯管报工'" :leftArrow="true" @click-left="GoBackAndCheck8i7c"><template #right><fm-popover ref="popover" :offset="{top:0, left:7}"><fm-icon name="other"></fm-icon><template #content><div class="fm-popover-item" v-if="true" @click="LoadAndAddForCard8i7c"><div class="fm-popover-item-container"><div class="fm-popover-item-content">新增</div></div></div><div class="fm-popover-item" v-if="true" @click="Cancel8i7c"><div class="fm-popover-item-container"><div class="fm-popover-item-content">取消</div></div></div></template></fm-popover></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="card-page-content-container8i7c"><div v-if="true" id="card-page-form8i7c"><div class="fm-input-wrapper" v-if="true" ref="reportQty_438d1591_9c6b_div" bindingpath="reportQty"><fm-input v-model="form.reportQty.value" :label="'报工数量'" :placeholder="'请输入数字'" :required="false" :readonly="false" :disabled="false" :precision="0" input-align="right" :error-message="form.reportQty.validationResult && form.reportQty.validationResult.message" error-message-align="right" type="number" id="reportQty_438d1591_9c6b"></fm-input></div></div></div><div class="fm-page-footer" v-if="true" id="card-page-footer-container8i7c"><fm-button v-if="true" id="button_5486" type="primary" :disabled="false" :block="true" :round="true" size="normal" @click="cardpageviewmodel8i7cbendreport1">弯管报工</fm-button></div></div>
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
import {CardPageComponent8i7cProvider} from "./card-page-component8i7c.provider";




export default
{
    name : 'CardPageComponent8i7cComponent',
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
        
        ...mapCommandMethods(['LoadPageForCard8i7c','LoadAndAddForCard8i7c','LoadAndEditForCard8i7c','Save8i7c','Cancel8i7c','GoBackAndCheck8i7c','numericBoxFieldValueChanged2','cardpageviewmodel8i7cbendreport1']),
        goBack() { this.url === document.URL && this.$viewModel.GoBackAndCheck8i7c();},
        
        
    },
    components:{
        
        
    },
    beforeCreate(){
        
    // 创建ViewModel
    const viewModelOptions = {
      id: 'card-page-component8i7c',
      
      providers: CardPageComponent8i7cProvider
    };
    this.$initPage(viewModelOptions);
        
        
        beforeCreateByVueAdapter && beforeCreateByVueAdapter(this);
        // 初始加载数据
        //this.pageLoad();
        //this.$viewModel.load();
    },
    created(){
        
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
