
<template>
  <router-view v-slot="{ Component }">
    <component :is="Component" />
  </router-view>
</template>

<script>
import { AppOptions, FORM_PATH_TOKEN, FORM_ID_TOKEN, FORM_RULE_PUSH_MODE_TOKEN, VALIDATION_RULE_TOKEN, CONTROL_STATE_INTERCEPTOR_TOKEN, TranslateService} from '@farris/mobile-devkit';
import { FrameworkSessionService } from '@farris/mobile-bef';
import { COMMAND_SERVICES_APP_PROVIDERS, ROUTER_INSTANCE_TOKEN,LangService} from '@farris/mobile-command-services';
import { DevkitPlugin,beforeRouteEnterByVueAdapter, initdataOptions, handleFormMetadataOptions } from '@farris/mobile-vue-adapter';
import { ModelProviders } from './models/model.provider';
import { validationRule } from './validation';


const lang = { "zh-CHS": undefined};



const dataOptions  = { 
  
}
initdataOptions(dataOptions);

export default{
    name: 'pipelinesectioninformation',
    components:{},
    data() {
      return {
        transitionName: '',
      };
    },
    beforeRouteEnter(to, from, next) {
      beforeRouteEnterByVueAdapter(to, from, next,dataOptions);
    },
    beforeCreate(){
      handleFormMetadataOptions({"enableTextArea":true,"renderMode":"compile"});
      const appOptions = {
        id: 'pipelinesectioninformation',
        providers: [
          ...ModelProviders,
          
          { provide: FrameworkSessionService, useClass: FrameworkSessionService, deps: []},
          { provide: ROUTER_INSTANCE_TOKEN, useValue: this.$router },
          
          { provide: FORM_ID_TOKEN, useValue: 'cd5baca3-6042-4efa-a4fd-f82bfd41a24b'},
          { provide: FORM_RULE_PUSH_MODE_TOKEN, useValue: 'pushToWF'},
          { provide: VALIDATION_RULE_TOKEN, useValue: validationRule},
          ...COMMAND_SERVICES_APP_PROVIDERS,
          
        ]
      };
      this.$createApp(appOptions);
    }
};
</script>
