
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

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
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
import { DGMOMGLHQYSYGXCNRepository } from '../../models/dgmomglhqysygxcnrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelopenEdit1Handler } from '../../viewmodels/handlers/rootviewmodelopenedit1handler';
import { SycnjcsjlistFrmControllerService as SycnjcsjlistFrmControllerService1 } from '../../services/sycnjcsjlist_frm_controller';
import { DGMOMGLHQYSYGXCNProxy } from '../../models/dgmomglhqysygxcnproxy';

const FORM_CONTROLS = {
    'modalcontainer_2951' : {
        "useIsolateJs": true,
        "modalInstance": modalcontainer_2951
    }
}
export function modalcontainer_2951(options: any, parameter: {
    injector: any, uiState: any, modalService: any, eventBus: any,componentCallback:any,modalInstanceCallback:any,dialogServiceInstance:any
}) {
    const subject = new Subject<any>();
    System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/sycnjcsjcard/sycnjcsjcard.js?v=" + new Date().getTime()).then(data => {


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
                    
                        if (declaration["name"] == "saveclick"){
                            declaration["token"] = "sycnjcsjlist-sycnjcsjcard-801043824";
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
        { provide: Repository, useExisting: DGMOMGLHQYSYGXCNRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        SycnjcsjlistFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '9313cd4d-d399-48b0-b362-4da6c0697c45' },
        DGMOMGLHQYSYGXCNProxy,
        DGMOMGLHQYSYGXCNRepository,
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
        { provide: FORM_ID, useValue: "535cd21d-d750-4ba9-b73e-1d715713ad40" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenEdit1Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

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
        "id": "button-view",
        "text": this.langService.transform("button-view", this.lang, "查看"),
        "resourceId": "button-view",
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

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': false,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelopenEdit1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "b1b588b1-0e88-4194-8ad0-445568830918",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b1b588b1-0e88-4194-8ad0-445568830918", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b1b588b1-0e88-4194-8ad0-445568830918/placeHolder", this.lang, ""),
            "control": {"id":"b1b588b1-0e88-4194-8ad0-445568830918","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5887ddb3-db51-435e-a8db-220d7ecbd7d3",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5887ddb3-db51-435e-a8db-220d7ecbd7d3", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5887ddb3-db51-435e-a8db-220d7ecbd7d3/placeHolder", this.lang, ""),
            "control": {"id":"5887ddb3-db51-435e-a8db-220d7ecbd7d3","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "b6104432-b8b7-49ab-ab2e-489a75ac8bc7",
            "labelCode": "MomMaterialnew.MomMaterialnew",
            "code": "MomMaterialnew",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b6104432-b8b7-49ab-ab2e-489a75ac8bc7", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b6104432-b8b7-49ab-ab2e-489a75ac8bc7/placeHolder", this.lang, ""),
            "control": {"id":"b6104432-b8b7-49ab-ab2e-489a75ac8bc7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cb05d672-5d33-449a-ba90-36c19db73bc9",
            "labelCode": "MomMaterialnew.MomMaterialnew_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cb05d672-5d33-449a-ba90-36c19db73bc9", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cb05d672-5d33-449a-ba90-36c19db73bc9/placeHolder", this.lang, ""),
            "control": {"id":"cb05d672-5d33-449a-ba90-36c19db73bc9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a4d9ea0e-e6e1-4835-a31f-831e0045c4bd",
            "labelCode": "MomMaterialnew.MomMaterialnew_MomMaterialQuality",
            "code": "MomMaterialQuality",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a4d9ea0e-e6e1-4835-a31f-831e0045c4bd", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a4d9ea0e-e6e1-4835-a31f-831e0045c4bd/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYSYGXCN.momMaterialnew_MomMaterialnew_MomMaterialQuality",
                "textField": "momMaterialQuality",
                "valueField": "momMaterialQuality",
                "idField": "id",
                "helpId": "93ac746c-2469-44e4-bd13-f0bab51814be",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "d566f716-5d6c-4f9b-9b69-a042c548e328",
            "labelCode": "MomLowerLimitWallThickness",
            "code": "MomLowerLimitWallThickness",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d566f716-5d6c-4f9b-9b69-a042c548e328", this.lang, "壁厚范围"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d566f716-5d6c-4f9b-9b69-a042c548e328/placeHolder", this.lang, ""),
            "control": {"id":"d566f716-5d6c-4f9b-9b69-a042c548e328","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "b65a8988-4121-46c1-a738-5036c02c1441",
            "labelCode": "MomUpperLimitWallThickness",
            "code": "MomUpperLimitWallThickness",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b65a8988-4121-46c1-a738-5036c02c1441", this.lang, "壁厚上限值"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b65a8988-4121-46c1-a738-5036c02c1441/placeHolder", this.lang, ""),
            "control": {"id":"b65a8988-4121-46c1-a738-5036c02c1441","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "9b7a8f34-2557-4ca4-b63c-4684bf23ec58",
            "labelCode": "MomLowerLimitOperator",
            "code": "MomLowerLimitOperator",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58", this.lang, "壁厚下限值比较符"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58/control/enumValues/0", this.lang, ">")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58/control/enumValues/1", this.lang, "≥")
                    }]
            }
        },
        {
            "id": "116c6cd2-0240-4388-9f80-77664ecb22e9",
            "labelCode": "MomUpperLimitOperator",
            "code": "MomUpperLimitOperator",
            "name": this.langService.transform("QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9", this.lang, "壁厚上限值比较符"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9/control/enumValues/0", this.lang, "<")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9/control/enumValues/1", this.lang, "≤")
                    }]
            }
        },
        {
            "id": "195dce91-ea94-4f8b-ba6c-b59df554946f",
            "labelCode": "MomWaterPressureScreenNo",
            "code": "MomWaterPressureScreenNo",
            "name": this.langService.transform("QueryScheme/query-scheme-1/195dce91-ea94-4f8b-ba6c-b59df554946f", this.lang, "每日可水压屏数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/195dce91-ea94-4f8b-ba6c-b59df554946f/placeHolder", this.lang, ""),
            "control": {"id":"195dce91-ea94-4f8b-ba6c-b59df554946f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dccc0e00-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"dccc0e00-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dccc0e00-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"dccc0e00-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "dccc0e00-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"dccc0e00-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dccc0e00-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dccc0e00-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"dccc0e00-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "71654e13-55f3-494c-8c5e-11422036b79c",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c/control/enumValues/false", this.lang, "false")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "a4d9ea0e-e6e1-4835-a31f-831e0045c4bd",
            "labelCode": "MomMaterialnew.MomMaterialnew_MomMaterialQuality",
            "code": "MomMaterialQuality",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a4d9ea0e-e6e1-4835-a31f-831e0045c4bd", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a4d9ea0e-e6e1-4835-a31f-831e0045c4bd/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYSYGXCN.momMaterialnew_MomMaterialnew_MomMaterialQuality",
                "textField": "momMaterialQuality",
                "valueField": "momMaterialQuality",
                "idField": "id",
                "helpId": "93ac746c-2469-44e4-bd13-f0bab51814be",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "d566f716-5d6c-4f9b-9b69-a042c548e328",
            "labelCode": "MomLowerLimitWallThickness",
            "code": "MomLowerLimitWallThickness",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d566f716-5d6c-4f9b-9b69-a042c548e328", this.lang, "壁厚范围"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d566f716-5d6c-4f9b-9b69-a042c548e328/placeHolder", this.lang, ""),
            "control": {"id":"d566f716-5d6c-4f9b-9b69-a042c548e328","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'sycnjcsjlist-sycnjcsjcard-801043824',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}