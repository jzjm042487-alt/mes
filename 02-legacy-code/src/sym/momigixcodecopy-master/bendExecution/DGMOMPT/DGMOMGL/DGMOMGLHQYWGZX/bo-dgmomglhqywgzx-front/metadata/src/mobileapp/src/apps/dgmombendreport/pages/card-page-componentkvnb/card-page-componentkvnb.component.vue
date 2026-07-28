
<template>
<div class="fm-page" v-if="true" id="card-page-containerkvnb"><div class="fm-page-header" v-if="true" id="card-page-header-containerkvnb"><fm-navbar v-if="true" :title="'划线报工'" :leftArrow="true" @click-left="GoBackAndCheckkvnb"><template #right><fm-popover ref="popover" :offset="{top:0, left:7}"><fm-icon name="other"></fm-icon><template #content><div class="fm-popover-item" v-if="true" @click="LoadAndAddForCardkvnb"><div class="fm-popover-item-container"><div class="fm-popover-item-content">新增</div></div></div><div class="fm-popover-item" v-if="true" @click="Cancelkvnb"><div class="fm-popover-item-container"><div class="fm-popover-item-content">取消</div></div></div></template></fm-popover></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="card-page-content-containerkvnb"><div v-if="true" id="card-page-formkvnb"><div class="fm-input-wrapper" v-if="true" ref="lineationFinshNum_60e2e9fb_d7mf_div" bindingpath="lineationFinshNum"><fm-input v-model="form.lineationFinshNum.value" :label="'划线完工数量'" :placeholder="'请输入数字'" :required="false" :readonly="false" :disabled="false" :precision="0" input-align="right" :error-message="form.lineationFinshNum.validationResult && form.lineationFinshNum.validationResult.message" error-message-align="right" type="number" id="lineationFinshNum_60e2e9fb_d7mf"></fm-input></div></div></div><div class="fm-page-footer" v-if="true" id="card-page-footer-containerkvnb"><fm-button v-if="true" id="button_4693" type="primary" :disabled="false" :block="true" :round="true" size="normal" @click="cardpageviewmodelkvnbnumericBoxFieldreport1">划线报工</fm-button></div></div>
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
import {CardPageComponentkvnbProvider} from "./card-page-componentkvnb.provider";




export default
{
    name : 'CardPageComponentkvnbComponent',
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
        
        ...mapCommandMethods(['LoadPageForCardkvnb','LoadAndAddForCardkvnb','LoadAndEditForCardkvnb','Savekvnb','Cancelkvnb','GoBackAndCheckkvnb','numericBoxFieldValueChanged','cardpageviewmodelkvnbnumericBoxFieldreport1']),
        goBack() { this.url === document.URL && this.$viewModel.GoBackAndCheckkvnb();},
        
        
    },
    components:{
        
        
    },
    beforeCreate(){
        
    // 创建ViewModel
    const viewModelOptions = {
      id: 'card-page-componentkvnb',
      
      providers: CardPageComponentkvnbProvider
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
