
<template>
<div class="fm-page" v-if="true" id="list-page-container"><div class="fm-page-header" v-if="false" id="list-page-header-container"><fm-navbar v-if="true" :leftArrow="true" @click-left="GoBack"><template #right></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="list-page-content-container"><fm-tabs v-if="true" id="detail-tab" :fill="true" ref="detail-tab"><fm-tabs v-if="true" id="detail-tab" :fill="true" ref="detail-tab"><fm-tab v-if="true" id="tab-page" name="tab-page"><fm-filter v-if="false" ref="queryscheme_9424" :searchFields="'productionLineCode'" :placeholder="'搜索'" :useSearch="true" :fieldConfigs="[{&quot;id&quot;:&quot;4bfe2d0b-9568-4ae8-b4af-ec563b2deba1&quot;,&quot;labelCode&quot;:&quot;productionLineCode&quot;,&quot;code&quot;:&quot;productionLineCode&quot;,&quot;name&quot;:&quot;产线编码&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;4bfe2d0b-9568-4ae8-b4af-ec563b2deba1&quot;,&quot;controltype&quot;:&quot;text&quot;,&quot;require&quot;:false}}]" @confirm="listpageviewmodelquerySchemeOnQuery1" id="queryscheme_9424"></fm-filter><div v-if="true" id="form_1196"><div class="fm-input-wrapper" v-if="true" ref="reportCode_812624dd_enaa_div" bindingpath="reportCode"><fm-scan-input v-model="form.reportCode.value" :label="'设备条码'" :placeholder="'请输入设备条码'" :required="false" :readonly="false" :disabled="false" input-align="right" :error-message="form.reportCode.validationResult && form.reportCode.validationResult.message" error-message-align="right" id="reportCode_812624dd_enaa"><template #title><span>设备条码</span>
<fm-popover :hasMask="false" placement="topLeft" className="fm-input-label-tips" :offset="{left: -5}">
<fm-icon name="s-illustrate-o"/>
<template #content>
<div class="fm-input-label-tips-content"><span>设备条码为32位及以上</span></div>
</template>
</fm-popover></template></fm-scan-input></div><div class="fm-input-wrapper" v-if="true" ref="productionLineCode_4bfe2d0b_czjt_div" bindingpath="productionLineCode"><fm-input v-model="form.productionLineCode.value" :label="'产线编码'" :required="false" :readonly="false" :disabled="false" :maxlength="36" input-align="right" :error-message="form.productionLineCode.validationResult && form.productionLineCode.validationResult.message" error-message-align="right" type="text" id="productionLineCode_4bfe2d0b_czjt"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="productionLineInfo_c2f644a5_r44a_div" bindingpath="productionLineInfo"><fm-input v-model="form.productionLineInfo.value" :label="'产线信息'" :placeholder="'请输入文本'" :required="false" :readonly="true" :disabled="false" :maxlength="5000" input-align="right" :error-message="form.productionLineInfo.validationResult && form.productionLineInfo.validationResult.message" error-message-align="right" type="text" id="productionLineInfo_c2f644a5_r44a"></fm-input></div><div class="fm-input-wrapper" v-if="true" ref="productionLineName_eae450eb_734t_div" bindingpath="productionLineName"><fm-input v-model="form.productionLineName.value" :label="'产线名称'" :placeholder="'请输入文本'" :required="false" :readonly="true" :disabled="false" :maxlength="36" input-align="right" :error-message="form.productionLineName.validationResult && form.productionLineName.validationResult.message" error-message-align="right" type="text" id="productionLineName_eae450eb_734t"></fm-input></div></div><fm-listview v-if="true" ref="listView" :finished="uiState['listaviewState']['loadMoreFinished']" :loading="uiState['listaviewState']['loadMoreLoading']" :listRefreshing="uiState['listaviewState']['refreshLoading']" :list-data="entityListData" :enablePullRefresh="true" :multiple="false" :showSubmitBtn="false" :btns="[]" :fill="true" :immediateCheck="false"><template v-slot="props"><fm-swipecell :beforeShow="beforeShow"><template v-slot:right="{close}"><div class="fm-list-view-swipe-toolbar" v-if="true" @click.stop="RemoveById({ swipecellClose: close })">删除</div></template><div class="fm-listview-item-tmpl-wrapper" @click="listpageviewmodelsendData1"><div class="fm-tmpl-listview-common fm-tmpl-listview-card">
	<div class="fm-tmpl-listview-content">
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						项目名称：{{props.item.dispatchOrderId.dispatchOrderId_projectName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						工号：{{props.item.dispatchOrderId.dispatchOrderId_jobNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						部件图号：{{props.item.dispatchOrderId.dispatchOrderId_partsDrawingNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						部件名称：{{props.item.dispatchOrderId.dispatchOrderId_partsDrawingName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						零件图号：{{props.item.dispatchOrderId.dispatchOrderId_componentDrawingNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						零件名称：{{props.item.dispatchOrderId.dispatchOrderId_componentDrawingName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						执行工序：{{props.item.executeProcess}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						计划数量：{{props.item.dispatchNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						已报数量：{{props.item.reportQty}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						设备报工：{{props.item.reportingEquipment}}
					</div>
				</div>
			</div>
		</div>
	</div>
</div></div></fm-swipecell></template></fm-listview></fm-tab></fm-tabs></fm-tabs></div><div class="position-absolute" v-if="true" id="floatcontainer_6210" style="bottom: 40px; right: 30px;overflow: auto;"><fm-button v-if="true" id="button_3608" type="primary" :disabled="false" :round="true" size="normal" @click="listpageviewmodelNavigate2">报工记录</fm-button></div></div>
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
import {ListPageComponentProvider} from "./list-page-component.provider";




export default
{
    name : 'ListPageComponentComponent',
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
        pageLoad(){this.$viewModel.listpageviewmodelmyload1();},
        ...mapCommandMethods(['LoadPageForList','LoadDataForList','OpenCardAndAdd','OpenCardAndEdit','RemoveById','RemoveByIds','GoBack','listpageviewmodelNavigate1','listpageviewmodelsendData1','listpageviewmodelquerySchemeOnQuery1','listpageviewmodelproductionLineCode1','listpageviewmodelNavigate2','listpageviewmodelmyload1','buttonClick']),
        
        beforeShow() {
          return new Promise((resolve )=>{
            setTimeout(()=>{
              resolve()
            }, 100)
          })
        },
        
    },
    components:{
        
        
    },
    beforeCreate(){
        
    // 创建ViewModel
    const viewModelOptions = {
      id: 'list-page-component',
      
      providers: ListPageComponentProvider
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
        
        
        this.$unbindComponentExtenders(this.$refs);
        beforeUnmountByVueAdapter && beforeUnmountByVueAdapter(this);
    }
}
</script>
<style>

</style>
