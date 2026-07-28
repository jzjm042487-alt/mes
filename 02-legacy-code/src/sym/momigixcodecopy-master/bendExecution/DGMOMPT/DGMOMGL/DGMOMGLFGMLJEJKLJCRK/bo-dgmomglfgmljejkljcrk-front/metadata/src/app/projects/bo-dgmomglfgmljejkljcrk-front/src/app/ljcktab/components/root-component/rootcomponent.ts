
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
import { DGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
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
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelmymethodCK1Handler } from '../../viewmodels/handlers/rootviewmodelmymethodck1handler';
import { rootviewmodeltoolBarItemClickCK1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclickck1handler';
import { rootviewmodelmymethodCK2Handler } from '../../viewmodels/handlers/rootviewmodelmymethodck2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelopenDialog4Handler } from '../../viewmodels/handlers/rootviewmodelopendialog4handler';
import { LJCKTABFrmControllerService as LJCKTABFrmControllerService1 } from '../../services/ljcktab_frm_controller';
import { DGMOMLJCRKSYMProxy } from '../../models/dgmomljcrksymproxy';
import { Modalcontainer3328ljckwhRootComponent } from '../../externalcomponents/modalcontainer_3328/ljckwh/components/root-component/rootcomponent';
import { Modalcontainer6126partouthistoryRootComponent } from '../../externalcomponents/modalcontainer_6126/partouthistory/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_3328' : Modalcontainer3328ljckwhRootComponent,
    'modalcontainer_6126' : Modalcontainer6126partouthistoryRootComponent,
    'modalcontainer_5782' : {
        "useIsolateJs": true,
        "modalInstance": modalcontainer_5782
    },
}
export function modalcontainer_5782(options: any, parameter: {
    injector: any, uiState: any, modalService: any, eventBus: any,componentCallback:any,modalInstanceCallback:any,dialogServiceInstance:any
}) {
    const subject = new Subject<any>();
    System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljtkwh/ljtkwh.js?v=" + new Date().getTime()).then(data => {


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
        { provide: Repository, useExisting: DGMOMLJCRKSYMRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        LJCKTABFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'b8763457-39ee-4aaa-8cf5-56a3b65f2b33' },
        DGMOMLJCRKSYMProxy,
        DGMOMLJCRKSYMRepository,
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
        { provide: FORM_ID, useValue: "5ece6c49-94c3-424f-84ca-72f8ab3b06e0" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethodCK1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClickCK1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethodCK2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog4Handler, multi: true },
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
        "id": "button-view",
        "text": this.langService.transform("button-view", this.lang, "复制"),
        "resourceId": "button-view",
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
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-qthj",
        "text": this.langService.transform("toolBarItem-qthj", this.lang, "退库"),
        "resourceId": "toolBarItem-qthj",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'toolBarItem-qthj': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-view': true,
        'button-edit': true,
        'toolBarItem-qthj': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-view': 
                this.viewModel.rootviewmodeltoolBarItemClickCK1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethodCK1(args);
                break;
            case 'toolBarItem-qthj': 
                this.viewModel.rootviewmodelmymethodCK2(args);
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
            "id": "e66bcd31-7369-45d9-a8e5-d2b03e20c911",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e66bcd31-7369-45d9-a8e5-d2b03e20c911", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e66bcd31-7369-45d9-a8e5-d2b03e20c911/placeHolder", this.lang, ""),
            "control": {"id":"e66bcd31-7369-45d9-a8e5-d2b03e20c911","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "784c25a6-9b6a-4422-b55e-ecaaf7212c55",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/784c25a6-9b6a-4422-b55e-ecaaf7212c55", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/784c25a6-9b6a-4422-b55e-ecaaf7212c55/placeHolder", this.lang, ""),
            "control": {"id":"784c25a6-9b6a-4422-b55e-ecaaf7212c55","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "897977c2-45f5-4a38-afab-94dfe5d3d8c3",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/897977c2-45f5-4a38-afab-94dfe5d3d8c3", this.lang, "单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/897977c2-45f5-4a38-afab-94dfe5d3d8c3/placeHolder", this.lang, ""),
            "control": {"id":"897977c2-45f5-4a38-afab-94dfe5d3d8c3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e3abbf41-c3be-4ff2-b28c-8e0f2e516557",
            "labelCode": "MomManufacturers",
            "code": "MomManufacturers",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e3abbf41-c3be-4ff2-b28c-8e0f2e516557", this.lang, "厂商"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e3abbf41-c3be-4ff2-b28c-8e0f2e516557/placeHolder", this.lang, ""),
            "control": {"id":"e3abbf41-c3be-4ff2-b28c-8e0f2e516557","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2b0741a6-00f4-4bd3-8aa7-272beaeff73d", this.lang, "入库仓库id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2b0741a6-00f4-4bd3-8aa7-272beaeff73d/placeHolder", this.lang, ""),
            "control": {"id":"2b0741a6-00f4-4bd3-8aa7-272beaeff73d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "73316e43-5b2c-4e73-92ea-b9a94d3d9e4e",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/73316e43-5b2c-4e73-92ea-b9a94d3d9e4e", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/73316e43-5b2c-4e73-92ea-b9a94d3d9e4e/placeHolder", this.lang, ""),
            "control": {"id":"73316e43-5b2c-4e73-92ea-b9a94d3d9e4e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7731cc9b-4b84-4485-9b70-58720373b1a1",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7731cc9b-4b84-4485-9b70-58720373b1a1", this.lang, "出库仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7731cc9b-4b84-4485-9b70-58720373b1a1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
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
            "id": "3570dce1-f5d0-419f-983e-87f1ae1f9f0d",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3570dce1-f5d0-419f-983e-87f1ae1f9f0d", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3570dce1-f5d0-419f-983e-87f1ae1f9f0d/placeHolder", this.lang, ""),
            "control": {"id":"3570dce1-f5d0-419f-983e-87f1ae1f9f0d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8a95cf0c-4660-444f-8f8a-859cf08b393d",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8a95cf0c-4660-444f-8f8a-859cf08b393d", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8a95cf0c-4660-444f-8f8a-859cf08b393d/placeHolder", this.lang, ""),
            "control": {"id":"8a95cf0c-4660-444f-8f8a-859cf08b393d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2551dd5f-5c73-4fa5-837b-0064e43dc692",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2551dd5f-5c73-4fa5-837b-0064e43dc692", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2551dd5f-5c73-4fa5-837b-0064e43dc692/placeHolder", this.lang, ""),
            "control": {"id":"2551dd5f-5c73-4fa5-837b-0064e43dc692","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "faac5205-cee9-403b-9404-9a1ea1aee9be",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
            "code": "ID(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/faac5205-cee9-403b-9404-9a1ea1aee9be", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/faac5205-cee9-403b-9404-9a1ea1aee9be/placeHolder", this.lang, ""),
            "control": {"id":"faac5205-cee9-403b-9404-9a1ea1aee9be","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7650987d-8674-4e8d-af67-2e3477388ced",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
            "code": "Name(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7650987d-8674-4e8d-af67-2e3477388ced", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7650987d-8674-4e8d-af67-2e3477388ced/placeHolder", this.lang, ""),
            "control": {"id":"7650987d-8674-4e8d-af67-2e3477388ced","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "feb04bd3-5fb5-4e3e-838e-9b53644f0404",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
            "code": "ID(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/feb04bd3-5fb5-4e3e-838e-9b53644f0404", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/feb04bd3-5fb5-4e3e-838e-9b53644f0404/placeHolder", this.lang, ""),
            "control": {"id":"feb04bd3-5fb5-4e3e-838e-9b53644f0404","controltype":"text","require":false,"className":""}
        },
        {
            "id": "55ddf7c2-8d13-45a0-940e-b1b8eaf6b625",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
            "code": "MomFactoryName(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/55ddf7c2-8d13-45a0-940e-b1b8eaf6b625", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/55ddf7c2-8d13-45a0-940e-b1b8eaf6b625/placeHolder", this.lang, ""),
            "control": {"id":"55ddf7c2-8d13-45a0-940e-b1b8eaf6b625","controltype":"text","require":false,"className":""}
        },
        {
            "id": "05019912-ae3a-45e6-80e8-514173760800",
            "labelCode": "MomWarehouseId.MomWarehouseId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/05019912-ae3a-45e6-80e8-514173760800", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/05019912-ae3a-45e6-80e8-514173760800/placeHolder", this.lang, ""),
            "control": {"id":"05019912-ae3a-45e6-80e8-514173760800","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8df074cb-90d9-4574-a9ff-bd3d30a3ee64", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8df074cb-90d9-4574-a9ff-bd3d30a3ee64/placeHolder", this.lang, ""),
            "control": {"id":"8df074cb-90d9-4574-a9ff-bd3d30a3ee64","controltype":"date-time","require":false,"enableCustomFormat":true,"format":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","className":""}
        },
        {
            "id": "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
            "labelCode": "MomProductionPlan.MomProductionPlan",
            "code": "MomProductionPlan",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f8af019b-e9b6-4c2e-b590-82ffb01766ac", this.lang, "生产计划id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f8af019b-e9b6-4c2e-b590-82ffb01766ac/placeHolder", this.lang, ""),
            "control": {"id":"f8af019b-e9b6-4c2e-b590-82ffb01766ac","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8f643978-1fe1-405a-9b7d-9c5b981e98a5", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8f643978-1fe1-405a-9b7d-9c5b981e98a5/placeHolder", this.lang, ""),
            "control": {"id":"8f643978-1fe1-405a-9b7d-9c5b981e98a5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0492c93-0e8d-4e91-afe7-1799cf0c4d56", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0492c93-0e8d-4e91-afe7-1799cf0c4d56/placeHolder", this.lang, ""),
            "control": {"id":"b0492c93-0e8d-4e91-afe7-1799cf0c4d56","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e79daf77-9a1a-4983-a630-6b16ccdcc78d", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e79daf77-9a1a-4983-a630-6b16ccdcc78d/placeHolder", this.lang, ""),
            "control": {"id":"e79daf77-9a1a-4983-a630-6b16ccdcc78d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "758782d2-d9d3-46bb-8e6b-b84663bce99c",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/758782d2-d9d3-46bb-8e6b-b84663bce99c", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/758782d2-d9d3-46bb-8e6b-b84663bce99c/placeHolder", this.lang, ""),
            "control": {"id":"758782d2-d9d3-46bb-8e6b-b84663bce99c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "421fc487-47dd-42ed-998b-cb8214f8c335",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/421fc487-47dd-42ed-998b-cb8214f8c335", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/421fc487-47dd-42ed-998b-cb8214f8c335/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/421fc487-47dd-42ed-998b-cb8214f8c335/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/421fc487-47dd-42ed-998b-cb8214f8c335/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "996617f2-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/996617f2-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/996617f2-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"996617f2-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "996617f2-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/996617f2-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/996617f2-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"996617f2-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "996617f2-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/996617f2-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/996617f2-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"996617f2-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "996617f2-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/996617f2-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/996617f2-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"996617f2-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "205a3a7d-a1c5-4b68-a500-d1e7f8e1c879",
            "labelCode": "MomTotalNumber",
            "code": "MomTotalNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/205a3a7d-a1c5-4b68-a500-d1e7f8e1c879", this.lang, "库存总数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/205a3a7d-a1c5-4b68-a500-d1e7f8e1c879/placeHolder", this.lang, ""),
            "control": {"id":"205a3a7d-a1c5-4b68-a500-d1e7f8e1c879","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "a54c533b-fc29-4700-8e17-044541ee0a7d",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a54c533b-fc29-4700-8e17-044541ee0a7d", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a54c533b-fc29-4700-8e17-044541ee0a7d/placeHolder", this.lang, ""),
            "control": {"id":"a54c533b-fc29-4700-8e17-044541ee0a7d","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]},"className":""}
        },
        {
            "id": "88bff518-6850-4a17-85ae-62c2dc15e6af",
            "labelCode": "MomOutCode",
            "code": "MomOutCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/88bff518-6850-4a17-85ae-62c2dc15e6af", this.lang, "出库单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/88bff518-6850-4a17-85ae-62c2dc15e6af/placeHolder", this.lang, ""),
            "control": {"id":"88bff518-6850-4a17-85ae-62c2dc15e6af","controltype":"text","require":false,"className":""}
        },
        {
            "id": "620964b3-71b7-46d0-8495-fa824096a601",
            "labelCode": "MomDocumentState",
            "code": "MomDocumentState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/620964b3-71b7-46d0-8495-fa824096a601", this.lang, "单据状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/620964b3-71b7-46d0-8495-fa824096a601/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/620964b3-71b7-46d0-8495-fa824096a601/control/enumValues/0", this.lang, "已完成")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/620964b3-71b7-46d0-8495-fa824096a601/control/enumValues/1", this.lang, "存草稿")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/620964b3-71b7-46d0-8495-fa824096a601/control/enumValues/2", this.lang, "已红冲")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/620964b3-71b7-46d0-8495-fa824096a601/control/enumValues/3", this.lang, "待出库")
                    }]
            }
        },
        {
            "id": "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
            "labelCode": "MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1563fea8-84a6-4d49-9419-9a1c43a08f1f", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1563fea8-84a6-4d49-9419-9a1c43a08f1f/placeHolder", this.lang, ""),
            "control": {"id":"1563fea8-84a6-4d49-9419-9a1c43a08f1f","controltype":"text","require":false}
        },
        {
            "id": "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
            "labelCode": "MomPartName",
            "code": "MomPartName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c642cf8c-774c-455d-9e1a-f365dd69c9e2", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c642cf8c-774c-455d-9e1a-f365dd69c9e2/placeHolder", this.lang, ""),
            "control": {"id":"c642cf8c-774c-455d-9e1a-f365dd69c9e2","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "88bff518-6850-4a17-85ae-62c2dc15e6af",
            "labelCode": "MomOutCode",
            "code": "MomOutCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/88bff518-6850-4a17-85ae-62c2dc15e6af", this.lang, "出库单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/88bff518-6850-4a17-85ae-62c2dc15e6af/placeHolder", this.lang, ""),
            "control": {"id":"88bff518-6850-4a17-85ae-62c2dc15e6af","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8f643978-1fe1-405a-9b7d-9c5b981e98a5", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8f643978-1fe1-405a-9b7d-9c5b981e98a5/placeHolder", this.lang, ""),
            "control": {"id":"8f643978-1fe1-405a-9b7d-9c5b981e98a5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0492c93-0e8d-4e91-afe7-1799cf0c4d56", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0492c93-0e8d-4e91-afe7-1799cf0c4d56/placeHolder", this.lang, ""),
            "control": {"id":"b0492c93-0e8d-4e91-afe7-1799cf0c4d56","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8df074cb-90d9-4574-a9ff-bd3d30a3ee64", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8df074cb-90d9-4574-a9ff-bd3d30a3ee64/placeHolder", this.lang, ""),
            "control": {"id":"8df074cb-90d9-4574-a9ff-bd3d30a3ee64","controltype":"date-time","require":false,"enableCustomFormat":true,"format":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","className":""}
        },
        {
            "id": "7731cc9b-4b84-4485-9b70-58720373b1a1",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7731cc9b-4b84-4485-9b70-58720373b1a1", this.lang, "出库仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7731cc9b-4b84-4485-9b70-58720373b1a1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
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
            "id": "a54c533b-fc29-4700-8e17-044541ee0a7d",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a54c533b-fc29-4700-8e17-044541ee0a7d", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a54c533b-fc29-4700-8e17-044541ee0a7d/placeHolder", this.lang, ""),
            "control": {"id":"a54c533b-fc29-4700-8e17-044541ee0a7d","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]},"className":""}
        },
        {
            "id": "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
            "labelCode": "MomPartName",
            "code": "MomPartName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c642cf8c-774c-455d-9e1a-f365dd69c9e2", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c642cf8c-774c-455d-9e1a-f365dd69c9e2/placeHolder", this.lang, ""),
            "control": {"id":"c642cf8c-774c-455d-9e1a-f365dd69c9e2","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
            "labelCode": "MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1563fea8-84a6-4d49-9419-9a1c43a08f1f", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1563fea8-84a6-4d49-9419-9a1c43a08f1f/placeHolder", this.lang, ""),
            "control": {"id":"1563fea8-84a6-4d49-9419-9a1c43a08f1f","controltype":"text","require":false}
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'LJCKTAB-LJCKWH-8415676322',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}