
<template>
<div class="fm-page" v-if="true" id="card-page-container"><div class="fm-page-header" v-if="true" id="card-page-header-container"><fm-navbar v-if="true" :leftArrow="true" @click-left="GoBackAndCheck"><template #right><fm-popover ref="popover" :offset="{top:0, left:7}"><fm-icon name="other"></fm-icon><template #content><div class="fm-popover-item" v-if="true" @click="LoadAndAddForCard"><div class="fm-popover-item-container"><div class="fm-popover-item-content">新增</div></div></div><div class="fm-popover-item" v-if="true" @click="cardpageviewmodelCancel1"><div class="fm-popover-item-container"><div class="fm-popover-item-content">取消</div></div></div></template></fm-popover></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="card-page-content-container"><div v-if="true" id="card-page-form"><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber.value" :label="'工号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber.value" :label="'部件图号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber.value" :label="'零件图号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName.value" :label="'零件名称'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_068a6298_hkw1_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification.value" :label="'材质规格'" :placeholder="'请输入文本'" :required="false" :readonly="true" :disabled="false" :maxlength="36" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification.validationResult.message" error-message-align="right" type="text" id="momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_068a6298_hkw1"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour.value" :label="'单件工时'" :required="false" :readonly="true" :disabled="false" :precision="2" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour.validationResult.message" error-message-align="right" type="number" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour.value" :label="'准结工时'" :required="false" :readonly="true" :disabled="false" :precision="2" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour.validationResult.message" error-message-align="right" type="number" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momCompletedQuantNo_c3424bc2_s35o_div" bindingpath="momCompletedQuantNo"><fm-input v-model="form.momCompletedQuantNo.value" :label="'完工数量'" :placeholder="'请输入文本'" :required="false" :readonly="false" :disabled="false" :maxlength="36" input-align="right" :error-message="form.momCompletedQuantNo.validationResult && form.momCompletedQuantNo.validationResult.message" error-message-align="right" type="text" id="momCompletedQuantNo_c3424bc2_s35o"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour.value" :label="'合计工时'" :required="false" :readonly="true" :disabled="false" :precision="2" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour.validationResult.message" error-message-align="right" type="number" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momTotalHours_div" bindingpath="momTotalHours"><fm-input v-model="form.momTotalHours.value" :label="'总工时'" :required="false" :readonly="true" :disabled="false" :precision="0" input-align="right" :error-message="form.momTotalHours.validationResult && form.momTotalHours.validationResult.message" error-message-align="right" type="number" id="form_momTotalHours"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName.value" :label="'工序名称'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber.value" :label="'工序序号'" :required="false" :readonly="true" :disabled="false" :maxlength="10" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent.value" :label="'工序内容'" :required="false" :readonly="true" :disabled="false" :maxlength="2000" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="momClassesId_MomClassesId_MomClassesName_7200ddc0_ol6g_div" bindingpath="momClassesId_MomClassesId_MomClassesName"><fm-lookup-input v-model="form.momClassesId_MomClassesId_MomClassesName.value" :label="'班次名称'" :placeholder="'请输入文本'" :required="false" :readonly="false" :disabled="false" :title="'班次名称'" url="DGMOMGLSCZXBZBG.momClassesId_MomClassesId_MomClassesName" idField="id" textField="momClassesName" pageSize="20" type="List" :mapFields="{'id':'momClassesId.momClassesId','momClassesName':'momClassesId.momClassesId_MomClassesName'}" :useSearch="true" input-align="right" :error-message="form.momClassesId_MomClassesId_MomClassesName.validationResult && form.momClassesId_MomClassesId_MomClassesName.validationResult.message" error-message-align="right" id="momClassesId_MomClassesId_MomClassesName_7200ddc0_ol6g"></fm-lookup-input></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_planDate_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_planDate"><fm-datetime-picker v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_planDate.value" :label="'计划日期'" :placeholder="'请选择'" :required="false" :readonly="true" :disabled="false" type="datetime" :title="'计划日期'" format="yyyy-MM-dd HH:mm:ss" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_planDate.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_planDate.validationResult.message" error-message-align="right" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_planDate"></fm-datetime-picker></div><div class="fm-input-wrapper" v-if="true" ref="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_div" bindingpath="momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo"><fm-input v-model="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo.value" :label="'批次号'" :required="false" :readonly="true" :disabled="false" :maxlength="255" input-align="right" :error-message="form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo.validationResult && form.momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo.validationResult.message" error-message-align="right" type="text" id="form_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo"></fm-input></div><div class="fm-input-wrapper" v-if="false" ref="momBy9_ec57f097_pjxl_div" bindingpath="momBy9"><fm-lookup-input v-model="form.momBy9.value" :label="'备用字段9作为选择人帮助'" :placeholder="'请输入文本'" :required="false" :readonly="false" :disabled="false" :title="'备用字段9作为选择人帮助'" url="DGMOMGLSCZXBZBG.momBy9" idField="id" textField="momUserName" pageSize="20" type="List" :useSearch="true" searchField="momUserName" input-align="right" :error-message="form.momBy9.validationResult && form.momBy9.validationResult.message" error-message-align="right" id="momBy9_ec57f097_pjxl"></fm-lookup-input></div></div><fm-card v-if="true" id="child-dgmomhqybzbgdmx-card" :title="'班组报工单明细明细'" :collapsible="false" :actions="[]" style="padding-top: 12px;"><app-childlistdgmomhqybzbgdmxcomponent></app-childlistdgmomhqybzbgdmxcomponent><fm-lookup-input idField="id" searchField= "momUserName" textField="name" url="DGMOMGLSCZXBZBG.momBy9" multiSelect useAvatar :beforeGetData="beforeOpenHelp" @valueChange="onUserHelpChangee1ba">
	<template v-slot:template="slotProps">
		<fm-button type="info" block plain noBorder className="fm-btn-with-icon" @click="slotProps.click">
			<span class="fm-icon fm-icon-addbutton fm-btn-icon"></span>
			<span class="fm-btn-text">添加报工人员</span>
        </fm-button>
	</template>
    <template v-slot:cell="slotProps">
      <fm-cell :title="slotProps.item.name">
        <template #title>
          <span>{{ slotProps.item.momUserName }}</span>
        </template>
        <template #label>
          <span></span>
        </template>
      </fm-cell>
    </template>
</fm-lookup-input></fm-card></div><div class="fm-page-footer" v-if="true" id="card-page-footer-container"><div class="d-flex flex-row" v-if="true" id="card-page-buttongroup-container" style="padding-top: 8px; padding-bottom: 8px; padding-left: 16px; padding-right: 16px;overflow: auto;"><fm-button-group v-if="true" :items="[{'id': 'save-button','disable': false,'iconType': 's-save-o','text': '报工','visible': true,'click': cardpageviewmodeltoolBarItemClick21}]" type="button"></fm-button-group></div></div></div>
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


import AppChildListDgmomhqybzbgdmxComponent from "../child-list-dgmomhqybzbgdmx-component/child-list-dgmomhqybzbgdmx-component.component.vue";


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
        ...mapCommandMethods(['LoadPageForCard','LoadAndAddForCard','LoadAndEditForCard','Save','GoBackAndCheck','OpenChildCardAndAddFordgmomhqybzbgdmx','cardpageviewmodelapplyDatas1','onUserHelpChangee1ba','cardpageviewmodelCancel1','cardpageviewmodelmomCompletedQuantNoFieldValueChanged21','cardpageviewmodeltoolBarItemClick21']),
        goBack() { this.url === document.URL && this.$viewModel.GoBackAndCheck();},
        
        
    },
    components:{
        
    "app-childlistdgmomhqybzbgdmxcomponent": AppChildListDgmomhqybzbgdmxComponent,
        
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
