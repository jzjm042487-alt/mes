
<template>
<div class="fm-page" v-if="true" id="list-page-container"><div class="fm-page-header" v-if="true" id="list-page-header-container"><fm-navbar v-if="true" title="单列表" :leftArrow="true" @click-left="GoBack"><template #right></template></fm-navbar></div><div class="fm-page-main" v-if="true" id="list-page-content-container"><fm-filter v-if="true" ref="queryScheme" :searchFields="'jobNumber,partsDrawingNumber'" placeholder="搜索" :useSearch="true" :fieldConfigs="[{&quot;id&quot;:&quot;03343dfb-d86e-40d6-8177-13a2cda0148d&quot;,&quot;labelCode&quot;:&quot;jobNumber&quot;,&quot;code&quot;:&quot;jobNumber&quot;,&quot;name&quot;:&quot;工号&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;className&quot;:&quot;&quot;}},{&quot;id&quot;:&quot;c8b5258d-8f6c-4219-9e87-79b957846a70&quot;,&quot;labelCode&quot;:&quot;partsDrawingNumber&quot;,&quot;code&quot;:&quot;partsDrawingNumber&quot;,&quot;name&quot;:&quot;部件图号&quot;,&quot;control&quot;:{&quot;controltype&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;className&quot;:&quot;&quot;}}]" id="queryScheme"></fm-filter><fm-listview v-if="true" ref="listView" :finished="uiState['listaviewState']['loadMoreFinished']" :loading="uiState['listaviewState']['loadMoreLoading']" :listRefreshing="uiState['listaviewState']['refreshLoading']" :list-data="entityListData" :enablePullRefresh="true" :multiple="false" :showSubmitBtn="false" :btns="[]" :fill="true" :immediateCheck="false"><template v-slot="props"><fm-swipecell><template v-slot:right="{close}"><div class="fm-list-view-swipe-toolbar" v-if="true" @click.stop="RemoveById({ swipecellClose: close })">删除</div></template><div class="fm-listview-item-tmpl-wrapper" @click="OpenCardAndEdit"><div class="fm-tmpl-listview-common fm-tmpl-listview-card">
	<div class="fm-tmpl-listview-content">
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						工号：{{props.item.jobNumber}}
					</div>
				</div>
			</div>
		</div>
		<div class="fm-tmpl-row">
			<div class="fm-tmpl-col">
				<div class="fm-tmpl-label">
					<div class="fm-tmpl-label-text">
						部件图号：{{props.item.partsDrawingNumber}}
					</div>
				</div>
			</div>
		</div>
	</div>
</div></div></fm-swipecell></template></fm-listview></div></div>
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
        ...mapCommandMethods(['LoadPageForList','LoadDataForList','OpenCardAndAdd','OpenCardAndEdit','RemoveById','RemoveByIds','GoBack']),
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
