
<template>
<div class="fm-page" v-if="true" id="list-page-container"><div class="fm-page-header" v-if="true" id="list-page-header-container"><fm-navbar v-if="true" :leftArrow="true" @click-left="GoBack"><template #right></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="list-page-content-container"><fm-filter v-if="true" ref="queryScheme" :searchFields="'momSynchronizationStatus'" v-model="uiState.temp" :placeholder="'搜索'" :useSearch="true" :fieldConfigs="[{&quot;id&quot;:&quot;32394760-4101-4838-9efb-2f16749f036d&quot;,&quot;labelCode&quot;:&quot;MomEndTime&quot;,&quot;code&quot;:&quot;MomEndTime&quot;,&quot;name&quot;:&quot;日期&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;32394760-4101-4838-9efb-2f16749f036d&quot;,&quot;controltype&quot;:&quot;single-date&quot;,&quot;require&quot;:false,&quot;className&quot;:&quot;&quot;,&quot;format&quot;:&quot;yyyy-MM-dd&quot;,&quot;placeholder&quot;:&quot;&quot;,&quot;type&quot;:&quot;datetime&quot;,&quot;minValue&quot;:null,&quot;maxValue&quot;:null}},{&quot;id&quot;:&quot;65242deb-78b2-4fee-8a47-30a201eae1cb&quot;,&quot;labelCode&quot;:&quot;MomProductionLine.MomProductionLine&quot;,&quot;code&quot;:&quot;MomProductionLine&quot;,&quot;name&quot;:&quot;产线名称&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;65242deb-78b2-4fee-8a47-30a201eae1cb&quot;,&quot;controltype&quot;:&quot;help&quot;,&quot;require&quot;:false,&quot;helpId&quot;:&quot;7654051a-5ec0-4db2-b823-52e539ebc933&quot;,&quot;url&quot;:&quot;&quot;,&quot;idField&quot;:&quot;id&quot;,&quot;valueField&quot;:&quot;&quot;,&quot;textField&quot;:&quot;momLineName&quot;,&quot;mapFields&quot;:&quot;{'id':'momProductionLine.momProductionLine_ID'}&quot;,&quot;avatarField&quot;:&quot;&quot;,&quot;placeholder&quot;:&quot;&quot;,&quot;displayType&quot;:&quot;List&quot;,&quot;loadTreeDataType&quot;:&quot;default&quot;,&quot;multiSelect&quot;:false,&quot;className&quot;:&quot;&quot;,&quot;fullPath&quot;:&quot;&quot;,&quot;useSearch&quot;:true,&quot;onlySelectLeaf&quot;:false,&quot;customLeaf&quot;:null,&quot;cellTemplate&quot;:&quot;&quot;,&quot;preEventCmd&quot;:null,&quot;dataSource&quot;:{&quot;uri&quot;:&quot;DGMOMGLSCZXBZBG.momProductionLine&quot;,&quot;displayName&quot;:&quot;所属产线帮助&quot;,&quot;idField&quot;:&quot;id&quot;,&quot;type&quot;:&quot;ViewObject&quot;},&quot;uri&quot;:&quot;DGMOMGLSCZXBZBG.momProductionLine&quot;,&quot;useIdValue&quot;:true}}]" id="queryScheme"></fm-filter><fm-listview v-if="true" ref="listview_1336" :finished="uiState['listaviewState']['loadMoreFinished']" :loading="uiState['listaviewState']['loadMoreLoading']" :listRefreshing="uiState['listaviewState']['refreshLoading']" :list-data="entityListData" :enablePullRefresh="true" :multiple="false" :showSubmitBtn="false" :btns="[]" :fill="true" :immediateCheck="false"><template v-slot="props"><div class="fm-listview-item-tmpl-wrapper"><div class="fm-tmpl-listview-common fm-tmpl-listview-card">
	<div class="fm-tmpl-listview-content">
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						项目名称：{{props.item.momDispatchOrder.momDispatchOrder_projectName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						工号：{{props.item.momDispatchOrder.momDispatchOrder_jobNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						部件图号：{{props.item.momDispatchOrder.momDispatchOrder_partsDrawingNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						部件名称：{{props.item.momDispatchOrder.momDispatchOrder_partsDrawingName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						零件图号：{{props.item.momDispatchOrder.momDispatchOrder_componentDrawingNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						零件名称：{{props.item.momDispatchOrder.momDispatchOrder_componentDrawingName}}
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
						计划数量：{{props.item.momDispatchOrder.momDispatchOrder_qty}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						已报数量：{{props.item.momDispatchOrderDetail.momDispatchOrderDetail_reportQty}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						设备报工：{{props.item.momReportingEquipment}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						实际报工：{{props.item.momCompletedQuantNo}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						产线名称：{{props.item.momProductionLine.momProductionLine_MomLineName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						报工人：{{props.item.momPeportingWorker}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						报工时间：{{props.item.momEndTime}}
					</div>
				</div>
			</div>
		</div>
	</div>
</div></div></template></fm-listview></div></div>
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
        pageLoad(){this.$viewModel.LoadPageForList();},
        ...mapCommandMethods(['LoadPageForList','LoadDataForList','OpenCardAndAdd','OpenCardAndEdit','RemoveById','RemoveByIds','GoBack','listpageviewmodelfirstloadquery1','listpageviewmodelmyLoadData1']),
        goBack() { this.url === document.URL && this.$viewModel.GoBack();},
        
        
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
        this.$app.context.eventBus.subscribe("list-page-component",(event) => {if(event['type'] === 'LoadData'){this.$viewModel.LoadDataForList();}});
        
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
        this.$app.context.eventBus.unsubscribe("list-page-component"),
        window.removeEventListener("popstate", this.goBack, false); //false阻止默认事件
        this.$unbindComponentExtenders(this.$refs);
        beforeUnmountByVueAdapter && beforeUnmountByVueAdapter(this);
    }
}
</script>
<style>

</style>
