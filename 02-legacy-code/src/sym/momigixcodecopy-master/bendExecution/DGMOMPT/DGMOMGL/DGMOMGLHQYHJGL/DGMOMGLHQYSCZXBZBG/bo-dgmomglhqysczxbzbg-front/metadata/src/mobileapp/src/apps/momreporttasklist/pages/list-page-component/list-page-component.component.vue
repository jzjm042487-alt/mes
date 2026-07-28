
<template>
<div class="fm-page" v-if="true" id="list-page-container"><div class="fm-page-header" v-if="true" id="list-page-header-container"><fm-navbar v-if="true" :leftArrow="true" @click-left="GoBack"><template #right></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="list-page-content-container"><fm-tabs v-if="true" id="detail-tab" :fill="true" ref="detail-tab"><fm-tab v-if="true" :title="'已报工'" id="tab-page" name="tab-page"><fm-filter v-if="true" ref="queryScheme" :searchFields="'planDate,dispatchOrderId_dispatchOrderId_componentDrawingName,dispatchOrderId_dispatchOrderId_componentDrawingNumber,dispatchOrderId_dispatchOrderId_partsDrawingNumber,dispatchOrderId_dispatchOrderId_jobNumber'" :placeholder="'搜索'" :useSearch="true" :fieldConfigs="[{&quot;id&quot;:&quot;4204672f-9eb0-4f16-abdd-e29bb98fd4db&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_jobNumber&quot;,&quot;code&quot;:&quot;jobNumber&quot;,&quot;name&quot;:&quot;工号&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;className&quot;:&quot;&quot;}},{&quot;id&quot;:&quot;6bc0cf5a-d347-4843-9789-a6f059e85723&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_partsDrawingNumber&quot;,&quot;code&quot;:&quot;partsDrawingNumber&quot;,&quot;name&quot;:&quot;部件图号&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;className&quot;:&quot;&quot;}},{&quot;id&quot;:&quot;17ad546f-c33e-4436-ba28-d586614a7450&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_componentDrawingNumber&quot;,&quot;code&quot;:&quot;componentDrawingNumber&quot;,&quot;name&quot;:&quot;零件图号&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;className&quot;:&quot;&quot;}},{&quot;id&quot;:&quot;c3cd336e-aa2b-4d24-9cbc-5133e06ee97a&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_componentDrawingName&quot;,&quot;code&quot;:&quot;componentDrawingName&quot;,&quot;name&quot;:&quot;零件名称&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;className&quot;:&quot;&quot;}},{&quot;id&quot;:&quot;8ac558c9-08f7-49fc-aeca-c790fa8aae59&quot;,&quot;labelCode&quot;:&quot;planDate&quot;,&quot;code&quot;:&quot;planDate&quot;,&quot;name&quot;:&quot;计划日期&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;date&quot;,&quot;required&quot;:false,&quot;format&quot;:&quot;yyyy-MM-dd&quot;}}]" id="queryScheme"></fm-filter><fm-listview v-if="true" ref="listView" :finished="uiState['listaviewState']['loadMoreFinished']" :loading="uiState['listaviewState']['loadMoreLoading']" :listRefreshing="uiState['listaviewState']['refreshLoading']" :list-data="entityListData" :enablePullRefresh="true" :multiple="false" :showSubmitBtn="false" :btns="[]" :fill="true" :immediateCheck="false"><template v-slot="props"><fm-swipecell :beforeShow="beforeShow"><template v-slot:right="{close}"><div class="fm-list-view-swipe-toolbar" v-if="true" @click.stop="RemoveById({ swipecellClose: close })">删除</div></template><div class="fm-listview-item-tmpl-wrapper" @click="listpageviewmodelsendPageDatas1"><div class="fm-tmpl-listview-common fm-tmpl-listview-card">
	<div class="fm-tmpl-listview-content">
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
						工序序号：{{props.item.dispatchOrderId.dispatchOrderId_processSerialNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						工序名称：{{props.item.dispatchOrderId.dispatchOrderId_processName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						计划日期：{{props.item.planDate}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						班次名称：{{props.item.teamClasses.teamClasses_MomClassesName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						批次号：{{props.item.dispatchOrderId.dispatchOrderId_batchNo}}
					</div>
				</div>
			</div>
		</div>
        <div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						班组：{{props.item.teamId_teamId_MomTeamName}}
					</div>
				</div>
			</div>
		</div>
	</div>
</div></div></fm-swipecell></template></fm-listview></fm-tab><fm-tab v-if="true" :title="'未报工'" id="TabPage-2f9r" name="TabPage-2f9r"><fm-filter v-if="true" ref="queryscheme_2276" :searchFields="'dispatchOrderId_dispatchOrderId_jobNumber,dispatchOrderId_dispatchOrderId_partsDrawingNumber,dispatchOrderId_dispatchOrderId_componentDrawingNumber,dispatchOrderId_dispatchOrderId_componentDrawingName,planDate'" :placeholder="'搜索'" :useSearch="true" :fieldConfigs="[{&quot;id&quot;:&quot;4204672f-9eb0-4f16-abdd-e29bb98fd4db&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_jobNumber&quot;,&quot;code&quot;:&quot;jobNumber&quot;,&quot;name&quot;:&quot;工号&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;4204672f-9eb0-4f16-abdd-e29bb98fd4db&quot;,&quot;controltype&quot;:&quot;text&quot;,&quot;require&quot;:false}},{&quot;id&quot;:&quot;fd10f306-6d9f-4276-97ee-b5c9931b3f29&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_partsDrawingName&quot;,&quot;code&quot;:&quot;partsDrawingName&quot;,&quot;name&quot;:&quot;部件名称&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;fd10f306-6d9f-4276-97ee-b5c9931b3f29&quot;,&quot;controltype&quot;:&quot;text&quot;,&quot;require&quot;:false}},{&quot;id&quot;:&quot;17ad546f-c33e-4436-ba28-d586614a7450&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_componentDrawingNumber&quot;,&quot;code&quot;:&quot;componentDrawingNumber&quot;,&quot;name&quot;:&quot;零件图号&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;17ad546f-c33e-4436-ba28-d586614a7450&quot;,&quot;controltype&quot;:&quot;text&quot;,&quot;require&quot;:false}},{&quot;id&quot;:&quot;c3cd336e-aa2b-4d24-9cbc-5133e06ee97a&quot;,&quot;labelCode&quot;:&quot;dispatchOrderId.dispatchOrderId_componentDrawingName&quot;,&quot;code&quot;:&quot;componentDrawingName&quot;,&quot;name&quot;:&quot;零件名称&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;c3cd336e-aa2b-4d24-9cbc-5133e06ee97a&quot;,&quot;controltype&quot;:&quot;text&quot;,&quot;require&quot;:false}},{&quot;id&quot;:&quot;8ac558c9-08f7-49fc-aeca-c790fa8aae59&quot;,&quot;labelCode&quot;:&quot;planDate&quot;,&quot;code&quot;:&quot;planDate&quot;,&quot;name&quot;:&quot;计划日期&quot;,&quot;control&quot;:{&quot;id&quot;:&quot;8ac558c9-08f7-49fc-aeca-c790fa8aae59&quot;,&quot;controltype&quot;:&quot;date&quot;,&quot;require&quot;:false,&quot;className&quot;:&quot;&quot;,&quot;format&quot;:&quot;yyyy-MM-dd&quot;,&quot;placeholder&quot;:&quot;&quot;,&quot;type&quot;:&quot;date&quot;,&quot;minValue&quot;:null,&quot;maxValue&quot;:null}}]" id="queryscheme_2276"></fm-filter><fm-listview v-if="true" ref="listview_0415" :finished="uiState['listaviewState']['loadMoreFinished']" :loading="uiState['listaviewState']['loadMoreLoading']" :listRefreshing="uiState['listaviewState']['refreshLoading']" :list-data="entityListData" :enablePullRefresh="true" :multiple="false" :showSubmitBtn="false" :btns="[]" :fill="true" :immediateCheck="false"><template v-slot="props"><div class="fm-listview-item-tmpl-wrapper" @click="listpageviewmodelsendPageDatas1"><div class="fm-tmpl-listview-common fm-tmpl-listview-card">
	<div class="fm-tmpl-listview-content">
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
						工序序号：{{props.item.dispatchOrderId.dispatchOrderId_processSerialNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						工序名称：{{props.item.dispatchOrderId.dispatchOrderId_processName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						计划日期：{{props.item.planDate}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						班次名称：{{props.item.teamClasses.teamClasses_MomClassesName}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						批次号：{{props.item.dispatchOrderId.dispatchOrderId_batchNo}}
					</div>
				</div>
			</div>
		</div>
        <div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						班组：{{props.item.teamId_teamId_MomTeamName}}
					</div>
				</div>
			</div>
		</div>
	</div>
</div></div></template></fm-listview></fm-tab></fm-tabs></div></div>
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
        ...mapCommandMethods(['LoadPageForList','LoadDataForList','OpenCardAndAdd','OpenCardAndEdit','RemoveById','RemoveByIds','GoBack','listpageviewmodelNavigate1','listpageviewmodelsendPageDatas1']),
        goBack() { this.url === document.URL && this.$viewModel.GoBack();},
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
