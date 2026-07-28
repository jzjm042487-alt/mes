
<template>
<fm-listview v-if="true" ref="child-list-dgmomhqybzbgdmx-listview" :finished="true" :showFinishedText="false" :loading="uiState['listaviewState']['loadMoreLoading']" :list-data="entityListData" :multiple="false" :showSubmitBtn="false" :btns="[]" :immediateCheck="false"><template v-slot="props"><fm-swipecell :beforeShow="beforeShow"><template v-slot:right="{close}"><div class="fm-list-view-swipe-toolbar" v-if="true" @click.stop="RemoveChildFordgmomhqybzbgdmx({ swipecellClose: close })">删除</div></template><div class="fm-listview-item-tmpl-wrapper"><div class="fm-tmpl-listview-report">
	<div class="list-item">
		<fm-cell class="fm-no-hairline">
			<template #title>
			<span>报工人:</span><span>{{props.item.momUserName}}</span>
			</template>
		</fm-cell>
	</div>
	<fm-input type="number" 
     label="完工数量"
     :modelValue="props.item.momCompletedQuantNo" 
     placeholder="请输入完工数量"
     @update:modelValue="changeReportFieldValued9fe({id: props.item.id, field: 'momCompletedQuantNo', value: $event})"
	 :precision="0">
     </fm-input>


</div></div></fm-swipecell></template></fm-listview>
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
import {ChildListDgmomhqybzbgdmxComponentProvider} from "./child-list-dgmomhqybzbgdmx-component.provider";




export default
{
    name : 'ChildListDgmomhqybzbgdmxComponentComponent',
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
        
        ...mapCommandMethods(['OpenChildCardAndEditFordgmomhqybzbgdmx','RemoveChildFordgmomhqybzbgdmx','changeReportFieldValued9fe']),
        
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
      id: 'child-list-dgmomhqybzbgdmx-component',
      
      providers: ChildListDgmomhqybzbgdmxComponentProvider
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
