
<template>
<div class="fm-page" v-if="true" id="card-page-container"><div class="fm-page-header" v-if="true" id="card-page-header-container"><fm-navbar v-if="true" :leftArrow="true" @click-left="GoBackAndCheck"><template #right><fm-popover ref="popover" :offset="{top:0, left:7}"><fm-icon name="other"></fm-icon><template #content><div class="fm-popover-item" v-if="true" @click="LoadAndAddForCard"><div class="fm-popover-item-container"><div class="fm-popover-item-content">新增</div></div></div><div class="fm-popover-item" v-if="true" @click="Cancel"><div class="fm-popover-item-container"><div class="fm-popover-item-content">取消</div></div></div></template></fm-popover></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="card-page-content-container"><div v-if="true" id="card-page-form"><div class="fm-input-wrapper" v-if="true" ref="form_productionLineInfo_div" bindingpath="productionLineInfo"><fm-input v-model="form.productionLineInfo.value" :label="'产线信息'" :required="false" :readonly="true" :disabled="false" :maxlength="5000" input-align="right" :error-message="form.productionLineInfo.validationResult && form.productionLineInfo.validationResult.message" error-message-align="right" type="text" id="form_productionLineInfo"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_productionLineName_div" bindingpath="productionLineName"><fm-input v-model="form.productionLineName.value" :label="'产线名称'" :required="false" :readonly="true" :disabled="false" :maxlength="36" input-align="right" :error-message="form.productionLineName.validationResult && form.productionLineName.validationResult.message" error-message-align="right" type="text" id="form_productionLineName"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_productionLineCode_div" bindingpath="productionLineCode"><fm-input v-model="form.productionLineCode.value" :label="'产线编号'" :required="false" :readonly="true" :disabled="false" :maxlength="36" input-align="right" :error-message="form.productionLineCode.validationResult && form.productionLineCode.validationResult.message" error-message-align="right" type="text" id="form_productionLineCode"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName.value" :label="'项目名称'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber.value" :label="'工号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber.value" :label="'部件图号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber.value" :label="'零件图号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName.value" :label="'零件名称'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_executeProcess_div" bindingpath="executeProcess"><fm-input v-model="form.executeProcess.value" :label="'执行工序'" :required="false" :readonly="true" :disabled="false" :maxlength="5000" input-align="right" :error-message="form.executeProcess.validationResult && form.executeProcess.validationResult.message" error-message-align="right" type="text" id="form_executeProcess"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_iphy_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName.value" :label="'部件名称'" :placeholder="'请输入文本'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName.validationResult.message" error-message-align="right" type="text" id="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_iphy"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momDispatchOrderDetail_MomDispatchOrderDetail_reportQty_01af4cdd_kt1d_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_reportQty"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_reportQty.value" :label="'报工数量'" :placeholder="'请输入数字'" :required="false" :readonly="true" :disabled="false" :precision="2" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_reportQty.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_reportQty.validationResult.message" error-message-align="right" type="number" id="momDispatchOrderDetail_MomDispatchOrderDetail_reportQty_01af4cdd_kt1d"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_w3zu_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty.value" :label="'计划数量'" :placeholder="'请输入数字'" :required="false" :readonly="true" :disabled="false" :precision="0" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty.validationResult.message" error-message-align="right" type="number" id="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_w3zu"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="reportingEquipment_d0639be3_spyo_div" bindingpath="reportingEquipment"><fm-input v-model="form.reportingEquipment.value" :label="'设备报工数量'" :placeholder="'请输入数字'" :required="false" :readonly="true" :disabled="false" :precision="0" input-align="right" :error-message="form.reportingEquipment.validationResult && form.reportingEquipment.validationResult.message" error-message-align="right" type="number" id="reportingEquipment_d0639be3_spyo"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momCompletedQuantNo_142ffdd9_5fyd_div" bindingpath="momCompletedQuantNo"><fm-input v-model="form.momCompletedQuantNo.value" :label="'实际报工'" :placeholder="'请输入文本'" :required="false" :readonly="false" :disabled="false" :maxlength="36" input-align="right" :error-message="form.momCompletedQuantNo.validationResult && form.momCompletedQuantNo.validationResult.message" error-message-align="right" type="text" id="momCompletedQuantNo_142ffdd9_5fyd"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momBinBarCode_f49fab7f_2738_div" bindingpath="momBinBarCode"><fm-scan-input v-model="form.momBinBarCode.value" :label="'料箱条码'" :required="false" :readonly="false" :disabled="false" input-align="right" :error-message="form.momBinBarCode.validationResult && form.momBinBarCode.validationResult.message" error-message-align="right" id="momBinBarCode_f49fab7f_2738"></fm-scan-input></div></div></div><div class="fm-page-footer" v-if="true" id="card-page-footer-container"><div class="d-flex flex-row" v-if="true" id="card-page-buttongroup-container" style="padding-top: 8px; padding-bottom: 8px; padding-left: 16px; padding-right: 16px;overflow: auto;"><fm-button-group v-if="true" :items="[{'id': 'save-button','disable': false,'iconType': 's-save-o','text': '报工','visible': true,'click': cardpageviewmodelreportFull1}]" type="button"></fm-button-group></div></div></div>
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
import {CardPageComponentProvider} from "./card-page-component.provider";




export default
{
    name : 'CardPageComponentComponent',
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
        pageLoad(){this.$viewModel.LoadPageForCard();},
        ...mapCommandMethods(['LoadPageForCard','LoadAndAddForCard','LoadAndEditForCard','Save','Cancel','GoBackAndCheck','cardpageviewmodeltakeData1','cardpageviewmodelNavigate1','cardpageviewmodelreportFull1']),
        goBack() { this.url === document.URL && this.$viewModel.GoBackAndCheck();},
        
        
    },
    components:{
        
        
    },
    beforeCreate(){
        
    // 创建ViewModel
    const viewModelOptions = {
      id: 'card-page-component',
      
      providers: CardPageComponentProvider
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
