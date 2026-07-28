
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { AppContext, FORM_ID,  PARAM_TYPE_TRANSFORM_TOKEN } from '@farris/devkit';
import { BE_SESSION_HANDLING_STRATEGY_TOKEN } from '@farris/bef';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { RootViewmodel } from '../../viewmodels/rootviewmodel';
import { DGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Search1Handler } from '../../viewmodels/handlers/search1handler';
import { RemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { View1Handler } from '../../viewmodels/handlers/view1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { DGMOMGLLJJCKGLSLCRKProxy } from '../../models/dgmomglljjckglslcrkproxy';


declare var System: any;
@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLLJJCKGLSLCRKRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'e0472053-97d0-40c7-a807-edf04a6f288f' },
        DGMOMGLLJJCKGLSLCRKProxy,
        DGMOMGLLJJCKGLSLCRKRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
        { provide: WEBAPI_PREFIX_TOKEN, useFactory: resolveBasePath, deps:[ GSPFrameworkCommonService ] },
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
        FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "4ede05aa-0fc2-4f49-b9e5-40c932695b6b" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Search1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: View1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild("QTRKLIST_vuf2_component", { read: ViewContainerRef }) QTRKLIST_vuf2_componentContainer: ViewContainerRef;
    @ViewChild("QTCKLIST_6v3x_component", { read: ViewContainerRef }) QTCKLIST_6v3x_componentContainer: ViewContainerRef;

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: RootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private frameworkService: FrameworkService,
        private applicationParamsService: ApplicationParamService,
        private verifyService: VerifyDetailService,
        private stateMachine: StateMachine,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
        System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomglsymqtslcrk-front/qtrklist/qtrklist.js?v=" + new Date().getTime()).then(data => {
            if (this.QTRKLIST_vuf2_componentContainer){
                this.QTRKLIST_vuf2_componentContainer.clear();
            }
            // 获取ngModuleFactory
            let ngModuleFactoryName = Object.keys(data)[0];
            const moduleFactory = data[ngModuleFactoryName] as NgModuleFactory<any>;
            const moduleRef = moduleFactory.create(this.injector);
            if (!moduleRef.instance.trans) {
                console.error("请重新部署子表单脚本，该脚本不符合独立加载要求");
                return;
            }
            moduleRef.instance.trans.resolve(null, null).subscribe(() => {
                const entryComponent = moduleRef["_bootstrapComponents"][0];
                const compFactory = moduleRef.componentFactoryResolver.resolveComponentFactory(entryComponent);


                const cmpRef = this.QTRKLIST_vuf2_componentContainer.createComponent<any>(
                    compFactory,
                    null,
                    this.QTRKLIST_vuf2_componentContainer.injector
                );

                const parentEventBus = this.context.eventBus;
                cmpRef.instance.context.eventBus = parentEventBus;
                cmpRef.instance.context.appContext.useIsoluteEventBus = true;
                cmpRef.instance.context.appContext.isoluteEventBus = parentEventBus;

                const ngDeclaration = cmpRef.instance.getDeclaration().getNgPublicEvent();
                if (ngDeclaration) {
                    Object.keys(ngDeclaration).forEach(t => {
                        const declaration = ngDeclaration[t];
                        // 修正引入脚本的事件定义
                        //declaration["name"]
                        //declaration["token"] = "zuhemain0710-child2form0710-7304474346";
                        
                    });
                    cmpRef.instance.getDeclaration().initWithDeclarations(cmpRef.instance, ngDeclaration);
                }
                
                const ngSubscription = cmpRef.instance.getSubscription().getNgEvents(cmpRef.instance);
                if (ngSubscription) {
                    Object.keys(ngSubscription).forEach(t => {
                        const subscription = ngSubscription[t];
                        // 修正引入脚本的事件定义
                        
                    });
                    cmpRef.instance.getSubscription().initWithSubscriptions(cmpRef.instance, ngSubscription);
                }
                
            });
        }).catch(function (error) {
            console.error('加载脚本发生错误', error);
        });
        System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomglsymqtslcrk-front/qtcklist/qtcklist.js?v=" + new Date().getTime()).then(data => {
            if (this.QTCKLIST_6v3x_componentContainer){
                this.QTCKLIST_6v3x_componentContainer.clear();
            }
            // 获取ngModuleFactory
            let ngModuleFactoryName = Object.keys(data)[0];
            const moduleFactory = data[ngModuleFactoryName] as NgModuleFactory<any>;
            const moduleRef = moduleFactory.create(this.injector);
            if (!moduleRef.instance.trans) {
                console.error("请重新部署子表单脚本，该脚本不符合独立加载要求");
                return;
            }
            moduleRef.instance.trans.resolve(null, null).subscribe(() => {
                const entryComponent = moduleRef["_bootstrapComponents"][0];
                const compFactory = moduleRef.componentFactoryResolver.resolveComponentFactory(entryComponent);


                const cmpRef = this.QTCKLIST_6v3x_componentContainer.createComponent<any>(
                    compFactory,
                    null,
                    this.QTCKLIST_6v3x_componentContainer.injector
                );

                const parentEventBus = this.context.eventBus;
                cmpRef.instance.context.eventBus = parentEventBus;
                cmpRef.instance.context.appContext.useIsoluteEventBus = true;
                cmpRef.instance.context.appContext.isoluteEventBus = parentEventBus;

                const ngDeclaration = cmpRef.instance.getDeclaration().getNgPublicEvent();
                if (ngDeclaration) {
                    Object.keys(ngDeclaration).forEach(t => {
                        const declaration = ngDeclaration[t];
                        // 修正引入脚本的事件定义
                        //declaration["name"]
                        //declaration["token"] = "zuhemain0710-child2form0710-7304474346";
                        
                    });
                    cmpRef.instance.getDeclaration().initWithDeclarations(cmpRef.instance, ngDeclaration);
                }
                
                const ngSubscription = cmpRef.instance.getSubscription().getNgEvents(cmpRef.instance);
                if (ngSubscription) {
                    Object.keys(ngSubscription).forEach(t => {
                        const subscription = ngSubscription[t];
                        // 修正引入脚本的事件定义
                        
                    });
                    cmpRef.instance.getSubscription().initWithSubscriptions(cmpRef.instance, ngSubscription);
                }
                
            });
        }).catch(function (error) {
            console.error('加载脚本发生错误', error);
        });
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.viewModel.verifycationChanged.subscribe((verifyInformations) => {
            if (verifyInformations.length) {
                this.verifyService.createVerify({
                    'parent': this.rootElement,
                    'verifyList': verifyInformations,
                    'showType': 'all',
                    'showList': true
                });
            } else {
                this.verifyService.clear();
            }
        });
        this.applicationParamsService.parseParams(this.route, this.frameworkService, this.viewModel, () => {
            this.onFormLoad();
        })
                
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.frameworkService = null;
        this.applicationParamsService = null;
        this.verifyService.clear();
        this.verifyService = null;
        this.stateMachine = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    tabToolbar9196 = {
        position: 'inHead',
        contents: [
        ]
    }
    tabToolbarZ809 = {
        position: 'inHead',
        contents: [
        ]
    }
    tabpage9196 = this.langService.transform("tabpage_9196", this.lang, "其他申领入库");
    tabpagez809 = this.langService.transform("tab-page-z809", this.lang, "其他申领出库");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    section9196 = {
        position: 'inHead',
        contents: [
        ]
    };
    Sectionsection9196MainTitle = this.langService.transform("Section/section_9196/mainTitle", this.lang, "主标题");
    Sectionsection9196SubTitle = this.langService.transform("Section/section_9196/subTitle", this.lang, "");
}