
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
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
import { DGMOMQUALITYDATAXCFZRepository } from '../../models/dgmomqualitydataxcfzrepository';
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
import { Filter1Handler } from '../../viewmodels/handlers/filter1handler';
import { rootviewmodelEnableDeactivateClick1Handler } from '../../viewmodels/handlers/rootviewmodelenabledeactivateclick1handler';
import { rootviewmodelEnableDeactivateClick2Handler } from '../../viewmodels/handlers/rootviewmodelenabledeactivateclick2handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelrefresh1Handler } from '../../viewmodels/handlers/rootviewmodelrefresh1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { rootviewmodelRemoveRows2Handler } from '../../viewmodels/handlers/rootviewmodelremoverows2handler';
import { DGMOMQUALITYDATAXCFZFrmControllerService as DGMOMQUALITYDATAXCFZFrmControllerService1 } from '../../services/dgmomqualitydataxcfz_frm_controller';
import { DGMOMQUALITYDATAXCFZProxy } from '../../models/dgmomqualitydataxcfzproxy';

const FORM_CONTROLS = {
    'modalcontainer_2432' : {
        "useIsolateJs": true,
        "modalInstance": modalcontainer_2432
    },
    'modalcontainer_4980' : {
        "useIsolateJs": true,
        "modalInstance": modalcontainer_4980
    }
}
export function modalcontainer_2432(options: any, parameter: {
    injector: any, uiState: any, modalService: any, eventBus: any,componentCallback:any,modalInstanceCallback:any,dialogServiceInstance:any
}) {
    const subject = new Subject<any>();
    System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomqualitydataxcfz-front/dgmomqualitydataxcfzwh/dgmomqualitydataxcfzwh.js?v=" + new Date().getTime()).then(data => {


        // 获取ngModuleFactory
        let ngModuleFactoryName = Object.keys(data)[0];
        const moduleFactory = data[ngModuleFactoryName] as NgModuleFactory<any>;
        const moduleRef = moduleFactory.create(parameter.injector);
        if (!moduleRef.instance.trans) {
            console.error("请重新编译、部署子表单脚本，该脚本不符合独立加载要求");
            throw new Error("请重新编译、部署子表单脚本，该脚本不符合独立加载要求");
        }
        moduleRef.instance.trans.resolve(null, null).subscribe(() => {
            const entryComponent = moduleRef["_bootstrapComponents"][0];
            const compFactory = moduleRef.componentFactoryResolver.resolveComponentFactory(entryComponent);


            const cmpRef: ComponentRef<any> = compFactory.create(parameter.injector);

            const parentEventBus = parameter.eventBus;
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
                    
                        if (declaration["name"] == "save"){
                            declaration["token"] = "DGMOMQUALITYDATAXCFZ-DGMOMQUALITYDATAXCFZWH-9038506400";
                        };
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
            
            if (parameter.componentCallback && typeof parameter.componentCallback === 'function'){
                parameter.componentCallback(cmpRef, { uistate: parameter.uiState });
            }

            let modalRef:any;
            if (parameter.modalInstanceCallback && typeof parameter.modalInstanceCallback==='function'){
                modalRef = parameter.modalInstanceCallback(cmpRef, options, parameter);
                subject.next(modalRef);
            }

        });
    }).catch(function (error) {
        console.error('加载脚本发生错误', error);
        throw new Error("加载脚本发生错误,请尝试重新编译打包该文件" + error);
    });
    return subject;
}

export function modalcontainer_4980(options: any, parameter: {
    injector: any, uiState: any, modalService: any, eventBus: any,componentCallback:any,modalInstanceCallback:any,dialogServiceInstance:any
}) {
    const subject = new Subject<any>();
    System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomqualitydataxcfz-front/dgmomqualitydataxcfzedit/dgmomqualitydataxcfzedit.js?v=" + new Date().getTime()).then(data => {


        // 获取ngModuleFactory
        let ngModuleFactoryName = Object.keys(data)[0];
        const moduleFactory = data[ngModuleFactoryName] as NgModuleFactory<any>;
        const moduleRef = moduleFactory.create(parameter.injector);
        if (!moduleRef.instance.trans) {
            console.error("请重新编译、部署子表单脚本，该脚本不符合独立加载要求");
            throw new Error("请重新编译、部署子表单脚本，该脚本不符合独立加载要求");
        }
        moduleRef.instance.trans.resolve(null, null).subscribe(() => {
            const entryComponent = moduleRef["_bootstrapComponents"][0];
            const compFactory = moduleRef.componentFactoryResolver.resolveComponentFactory(entryComponent);


            const cmpRef: ComponentRef<any> = compFactory.create(parameter.injector);

            const parentEventBus = parameter.eventBus;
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
                    
                        if (declaration["name"] == "保存"){
                            declaration["token"] = "DGMOMQUALITYDATAXCFZ-DGMOMQUALITYDATAXCFZEDIT-9038503239";
                        };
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
            
            if (parameter.componentCallback && typeof parameter.componentCallback === 'function'){
                parameter.componentCallback(cmpRef, { uistate: parameter.uiState });
            }

            let modalRef:any;
            if (parameter.modalInstanceCallback && typeof parameter.modalInstanceCallback==='function'){
                modalRef = parameter.modalInstanceCallback(cmpRef, options, parameter);
                subject.next(modalRef);
            }

        });
    }).catch(function (error) {
        console.error('加载脚本发生错误', error);
        throw new Error("加载脚本发生错误,请尝试重新编译打包该文件" + error);
    });
    return subject;
}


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
        { provide: Repository, useExisting: DGMOMQUALITYDATAXCFZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMQUALITYDATAXCFZFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMQUALITYDATAXCFZProxy,
        DGMOMQUALITYDATAXCFZRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "23c41205-c129-4b89-bfbe-3285a69e9ac6" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Search1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: View1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Filter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelEnableDeactivateClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelEnableDeactivateClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelrefresh1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows2Handler, multi: true },
]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: RootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];

    private _showType = 'modal';
    @Input()
    set showType(value) {
        this._showType = value;
    }
    get showType() {
        return this._showType;
    }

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
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
            'button-delete': true,
        }
            this.pageHeaderToolbarToolbarItemsVisibleStates.next(pageHeaderToolbarToolbarItemsvisibleStates);
    });

        this.pageHeaderToolbarToolbarItems.forEach((toolbarItem) => {
            
            const transformText = this.langService.transform(toolbarItem.resourceId, this.lang, toolbarItem.text);
            if (transformText) {
                toolbarItem.text = transformText;
            }
        });
        this.applicationParamsService.parseParams(this.route, this.frameworkService, this.viewModel, () => {
            this.onFormLoad();
        })
                
    }

    ngAfterViewInit(): void {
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
        this.viewModel.Filter1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("button-add", this.lang, "新增"),
        "resourceId": "button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("button-edit", this.lang, "编辑"),
        "resourceId": "button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "删除"),
        "resourceId": "button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelselectOpenTk1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows2(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    }
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "筛选");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "e69597d5-51ac-4267-8a1f-7620ef8bbe63",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e69597d5-51ac-4267-8a1f-7620ef8bbe63", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e69597d5-51ac-4267-8a1f-7620ef8bbe63/placeHolder", this.lang, ""),
            "control": {"id":"e69597d5-51ac-4267-8a1f-7620ef8bbe63","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "bba0cd8e-060f-4930-aac1-6dfc28b0365e",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bba0cd8e-060f-4930-aac1-6dfc28b0365e", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bba0cd8e-060f-4930-aac1-6dfc28b0365e/placeHolder", this.lang, ""),
            "control": {"id":"bba0cd8e-060f-4930-aac1-6dfc28b0365e","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "690599e0-338c-40c1-8c0b-5fde7a18bb32",
            "labelCode": "MomItemGrouping",
            "code": "MomItemGrouping",
            "name": this.langService.transform("QueryScheme/query-scheme-1/690599e0-338c-40c1-8c0b-5fde7a18bb32", this.lang, "分组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/690599e0-338c-40c1-8c0b-5fde7a18bb32/placeHolder", this.lang, ""),
            "control": {"id":"690599e0-338c-40c1-8c0b-5fde7a18bb32","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8",
            "labelCode": "MomState",
            "code": "MomState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8", this.lang, "启用停用状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8/control/enumValues/0", this.lang, "启用")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8/control/enumValues/1", this.lang, "停用")
                    }]
            }
        },
        {
            "id": "031a9403-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/031a9403-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/031a9403-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"031a9403-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "031a9403-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/031a9403-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/031a9403-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"031a9403-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "031a9403-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/031a9403-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/031a9403-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"031a9403-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "031a9403-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/031a9403-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/031a9403-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"031a9403-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "4b8e83e3-9588-4108-aed4-0b093ffc858e",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "1cf04fc0-1819-4a65-b27f-009109c8148a",
            "labelCode": "MomGroupingType",
            "code": "MomGroupingType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a", this.lang, "分组类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/1", this.lang, "检查项目分组")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/2", this.lang, "探伤项目分组")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/3", this.lang, "生产项目分组")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/4", this.lang, "缺陷项目分组")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/5", this.lang, "评片项目分组")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "1cf04fc0-1819-4a65-b27f-009109c8148a",
            "labelCode": "MomGroupingType",
            "code": "MomGroupingType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a", this.lang, "分组类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/1", this.lang, "检查项目分组")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/2", this.lang, "探伤项目分组")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/3", this.lang, "生产项目分组")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/4", this.lang, "缺陷项目分组")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/5", this.lang, "评片项目分组")
                    }]
            }
        },
        {
            "id": "690599e0-338c-40c1-8c0b-5fde7a18bb32",
            "labelCode": "MomItemGrouping",
            "code": "MomItemGrouping",
            "name": this.langService.transform("QueryScheme/query-scheme-1/690599e0-338c-40c1-8c0b-5fde7a18bb32", this.lang, "分组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/690599e0-338c-40c1-8c0b-5fde7a18bb32/placeHolder", this.lang, ""),
            "control": {"id":"690599e0-338c-40c1-8c0b-5fde7a18bb32","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'DGMOMQUALITYDATAXCFZ-DGMOMQUALITYDATAXCFZWH-9038506400',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }

    @NgSubscription({
        name: '保存',
        token: 'DGMOMQUALITYDATAXCFZ-DGMOMQUALITYDATAXCFZEDIT-9038503239',
    })
    public 保存(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
    modalfooter_4121_Options = {
        mainTitle: this.langService.transform("Header/modalfooter_4121/mainTitle", this.lang, ""),
        subTitle: this.langService.transform("Header/modalfooter_4121/subTitle", this.lang, ""),
        showIcon: false,
        iconName: "undefined",
        iconCls: "undefined",
        pgShow: false,
        pgPreDisabled: false,
        pgNextDisabled: false,
        showViewChange: false,
        toolbarCls: 'col-6',
        toolbarBtnSize: 'lg',
        toolbarPopDirection: 'top'
    };
    toolbarAllConfig = {};
    modalfooter_3562_Options = {
        mainTitle: this.langService.transform("Header/modalfooter_3562/mainTitle", this.lang, ""),
        subTitle: this.langService.transform("Header/modalfooter_3562/subTitle", this.lang, ""),
        showIcon: false,
        iconName: "undefined",
        iconCls: "undefined",
        pgShow: false,
        pgPreDisabled: false,
        pgNextDisabled: false,
        showViewChange: false,
        toolbarCls: 'col-6',
        toolbarBtnSize: 'lg',
        toolbarPopDirection: 'top'
    };
}