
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
import { rootviewmodelmymethodTK1Handler } from '../../viewmodels/handlers/rootviewmodelmymethodtk1handler';
import { rootviewmodeltoolBarItemClickTK1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclicktk1handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { ReturnstoreFrmControllerService as ReturnstoreFrmControllerService1 } from '../../services/returnstore_frm_controller';
import { DGMOMLJCRKSYMProxy } from '../../models/dgmomljcrksymproxy';
import { Modalcontainer0695partreturnhistoryRootComponent } from '../../externalcomponents/modalcontainer_0695/partreturnhistory/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_0695' : Modalcontainer0695partreturnhistoryRootComponent,
    'modalcontainer_5939' : {
        "useIsolateJs": true,
        "modalInstance": modalcontainer_5939
    },
}
export function modalcontainer_5939(options: any, parameter: {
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
                    
                        if (declaration["name"] == "saveclick"){
                            declaration["token"] = "Returnstore-LJTKWH-9513682922";
                        };
                        if (declaration["name"] == "savecaogao"){
                            declaration["token"] = "Returnstore-LJTKWH-9513686630";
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
        { provide: Repository, useExisting: DGMOMLJCRKSYMRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        ReturnstoreFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '2d6a337c-ef73-462d-a096-86c7d157c86f' },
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
        { provide: FORM_ID, useValue: "750c6130-faf7-4467-b9a1-85ac6fd9fcf5" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethodTK1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClickTK1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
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
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-view': true,
        'button-edit': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-view': 
                this.viewModel.rootviewmodeltoolBarItemClickTK1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethodTK1(args);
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
            "id": "be061dad-650e-4ca2-8ba9-e80491860e21",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be061dad-650e-4ca2-8ba9-e80491860e21", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be061dad-650e-4ca2-8ba9-e80491860e21/placeHolder", this.lang, ""),
            "control": {"id":"be061dad-650e-4ca2-8ba9-e80491860e21","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "1e512f95-74b2-40ec-9da7-e0b43b38291b",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1e512f95-74b2-40ec-9da7-e0b43b38291b", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1e512f95-74b2-40ec-9da7-e0b43b38291b/placeHolder", this.lang, ""),
            "control": {"id":"1e512f95-74b2-40ec-9da7-e0b43b38291b","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "0a8acc11-ea68-4531-8109-247192997ad8",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0a8acc11-ea68-4531-8109-247192997ad8", this.lang, "单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0a8acc11-ea68-4531-8109-247192997ad8/placeHolder", this.lang, ""),
            "control": {"id":"0a8acc11-ea68-4531-8109-247192997ad8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "df22ace6-6192-4cb5-a54b-6b9c22154c71",
            "labelCode": "MomManufacturers",
            "code": "MomManufacturers",
            "name": this.langService.transform("QueryScheme/query-scheme-1/df22ace6-6192-4cb5-a54b-6b9c22154c71", this.lang, "厂商"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/df22ace6-6192-4cb5-a54b-6b9c22154c71/placeHolder", this.lang, ""),
            "control": {"id":"df22ace6-6192-4cb5-a54b-6b9c22154c71","controltype":"text","require":false,"className":""}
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
            "id": "89adb265-20a4-490f-9471-8f89816d37d4",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/89adb265-20a4-490f-9471-8f89816d37d4", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/89adb265-20a4-490f-9471-8f89816d37d4/placeHolder", this.lang, ""),
            "control": {"id":"89adb265-20a4-490f-9471-8f89816d37d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4532776d-8fd6-4626-bbbd-e10f8455f4d8", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4532776d-8fd6-4626-bbbd-e10f8455f4d8/placeHolder", this.lang, ""),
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
            "id": "40fb00bc-cad5-438a-a81f-81b0fe5c4d67",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/40fb00bc-cad5-438a-a81f-81b0fe5c4d67", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/40fb00bc-cad5-438a-a81f-81b0fe5c4d67/placeHolder", this.lang, ""),
            "control": {"id":"40fb00bc-cad5-438a-a81f-81b0fe5c4d67","controltype":"text","require":false,"className":""}
        },
        {
            "id": "482c924f-b9c1-4a3e-943b-adce9a6ee759",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/482c924f-b9c1-4a3e-943b-adce9a6ee759", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/482c924f-b9c1-4a3e-943b-adce9a6ee759/placeHolder", this.lang, ""),
            "control": {"id":"482c924f-b9c1-4a3e-943b-adce9a6ee759","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ef140b7b-5bc2-4fb6-8c67-65833c46b136",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ef140b7b-5bc2-4fb6-8c67-65833c46b136", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ef140b7b-5bc2-4fb6-8c67-65833c46b136/placeHolder", this.lang, ""),
            "control": {"id":"ef140b7b-5bc2-4fb6-8c67-65833c46b136","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ece16ce0-451b-4cac-a22a-d905a7a86fd8",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
            "code": "ID(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ece16ce0-451b-4cac-a22a-d905a7a86fd8", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ece16ce0-451b-4cac-a22a-d905a7a86fd8/placeHolder", this.lang, ""),
            "control": {"id":"ece16ce0-451b-4cac-a22a-d905a7a86fd8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1579a0f8-0210-4397-819b-65bef210de7c",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
            "code": "Name(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1579a0f8-0210-4397-819b-65bef210de7c", this.lang, "车间名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1579a0f8-0210-4397-819b-65bef210de7c/placeHolder", this.lang, ""),
            "control": {"id":"1579a0f8-0210-4397-819b-65bef210de7c","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "63aa798c-fc5b-4fe3-902c-67cc74bb2510",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
            "code": "ID(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/63aa798c-fc5b-4fe3-902c-67cc74bb2510", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/63aa798c-fc5b-4fe3-902c-67cc74bb2510/placeHolder", this.lang, ""),
            "control": {"id":"63aa798c-fc5b-4fe3-902c-67cc74bb2510","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6d87ab2f-ff92-41a2-a5a0-210273cccf1d",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
            "code": "MomFactoryName(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6d87ab2f-ff92-41a2-a5a0-210273cccf1d", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6d87ab2f-ff92-41a2-a5a0-210273cccf1d/placeHolder", this.lang, ""),
            "control": {"id":"6d87ab2f-ff92-41a2-a5a0-210273cccf1d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b6d683ce-b2e2-4413-abe2-5ae588d22e28",
            "labelCode": "MomWarehouseId.MomWarehouseId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b6d683ce-b2e2-4413-abe2-5ae588d22e28", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b6d683ce-b2e2-4413-abe2-5ae588d22e28/placeHolder", this.lang, ""),
            "control": {"id":"b6d683ce-b2e2-4413-abe2-5ae588d22e28","controltype":"text","require":false,"className":""}
        },
        {
            "id": "19fc9a25-13ee-493b-a051-5e5e22b2b4bd",
            "labelCode": "MomDocumentType",
            "code": "MomDocumentType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd", this.lang, "单据类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd/control/enumValues/0", this.lang, "正常入库")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd/control/enumValues/2", this.lang, "正常出库")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd/control/enumValues/3", this.lang, "退库")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd/control/enumValues/4", this.lang, "报损入库")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19fc9a25-13ee-493b-a051-5e5e22b2b4bd/control/enumValues/5", this.lang, "报溢入库")
                    }]
            }
        },
        {
            "id": "1f3bc044-5269-4901-9329-0435ddf8c9ba",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1f3bc044-5269-4901-9329-0435ddf8c9ba", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1f3bc044-5269-4901-9329-0435ddf8c9ba/placeHolder", this.lang, ""),
            "control": {"id":"1f3bc044-5269-4901-9329-0435ddf8c9ba","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDocumentTime","endFieldCode":"MomDocumentTime","className":"","returnFormat":"yyyy-MM-dd"}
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
            "id": "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ddb9fbe-b2ae-4b91-b4c7-b534d5120661", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ddb9fbe-b2ae-4b91-b4c7-b534d5120661/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                "textField": "momJobNumber",
                "valueField": "id",
                "idField": "id",
                "helpId": "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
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
            "id": "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5f25e3d3-ec30-4607-8bd7-f7b013ee1661", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5f25e3d3-ec30-4607-8bd7-f7b013ee1661/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                "textField": "momPartsDrawingNumber",
                "valueField": "id",
                "idField": "id",
                "helpId": "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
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
            "id": "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b970d9cf-a349-4b83-9ed4-dfbb23545c9d", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b970d9cf-a349-4b83-9ed4-dfbb23545c9d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingName",
                "textField": "momJobNumber",
                "valueField": "id",
                "idField": "id",
                "helpId": "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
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
            "id": "cd581109-8723-447c-ac31-ea4964e08adf",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cd581109-8723-447c-ac31-ea4964e08adf", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cd581109-8723-447c-ac31-ea4964e08adf/placeHolder", this.lang, ""),
            "control": {"id":"cd581109-8723-447c-ac31-ea4964e08adf","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b16524ed-337b-444e-b623-586c11868bd9",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b16524ed-337b-444e-b623-586c11868bd9", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b16524ed-337b-444e-b623-586c11868bd9/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b16524ed-337b-444e-b623-586c11868bd9/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b16524ed-337b-444e-b623-586c11868bd9/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "de42e5a1-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"de42e5a1-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "de42e5a1-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"de42e5a1-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "de42e5a1-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de42e5a1-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"de42e5a1-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "b372f88d-8d85-4f19-95b8-2ba94bdc3f37",
            "labelCode": "MomTotalNumber",
            "code": "MomTotalNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b372f88d-8d85-4f19-95b8-2ba94bdc3f37", this.lang, "库存总数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b372f88d-8d85-4f19-95b8-2ba94bdc3f37/placeHolder", this.lang, ""),
            "control": {"id":"b372f88d-8d85-4f19-95b8-2ba94bdc3f37","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "e0eca3fe-31bf-419f-a3e7-3474afd4cc7f",
            "labelCode": "MomOutCode",
            "code": "MomOutCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0eca3fe-31bf-419f-a3e7-3474afd4cc7f", this.lang, "出库单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0eca3fe-31bf-419f-a3e7-3474afd4cc7f/placeHolder", this.lang, ""),
            "control": {"id":"e0eca3fe-31bf-419f-a3e7-3474afd4cc7f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e84b3570-a4cf-42c9-8fb6-8ab848857545",
            "labelCode": "MomReturnNumber",
            "code": "MomReturnNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e84b3570-a4cf-42c9-8fb6-8ab848857545", this.lang, "退库单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e84b3570-a4cf-42c9-8fb6-8ab848857545/placeHolder", this.lang, ""),
            "control": {"id":"e84b3570-a4cf-42c9-8fb6-8ab848857545","controltype":"text","require":false,"className":""}
        },
        {
            "id": "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/29f63b71-f8d9-4b4d-8010-d3aae1cddd90", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/29f63b71-f8d9-4b4d-8010-d3aae1cddd90/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momPartDrawingNumber",
                "textField": "drawing",
                "valueField": "id",
                "idField": "id",
                "helpId": "7c02c5e5-039a-473e-a4d3-456eb4778461",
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
            "id": "8944bbbb-813e-44ab-9841-bbe2e14f9a26",
            "labelCode": "MomDocumentState",
            "code": "MomDocumentState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8944bbbb-813e-44ab-9841-bbe2e14f9a26", this.lang, "单据状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8944bbbb-813e-44ab-9841-bbe2e14f9a26/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/8944bbbb-813e-44ab-9841-bbe2e14f9a26/control/enumValues/0", this.lang, "已完成")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/8944bbbb-813e-44ab-9841-bbe2e14f9a26/control/enumValues/1", this.lang, "存草稿")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/8944bbbb-813e-44ab-9841-bbe2e14f9a26/control/enumValues/2", this.lang, "已红冲")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/8944bbbb-813e-44ab-9841-bbe2e14f9a26/control/enumValues/3", this.lang, "待出库")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "e84b3570-a4cf-42c9-8fb6-8ab848857545",
            "labelCode": "MomReturnNumber",
            "code": "MomReturnNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e84b3570-a4cf-42c9-8fb6-8ab848857545", this.lang, "退库单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e84b3570-a4cf-42c9-8fb6-8ab848857545/placeHolder", this.lang, ""),
            "control": {"id":"e84b3570-a4cf-42c9-8fb6-8ab848857545","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4532776d-8fd6-4626-bbbd-e10f8455f4d8", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4532776d-8fd6-4626-bbbd-e10f8455f4d8/placeHolder", this.lang, ""),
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
            "id": "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ddb9fbe-b2ae-4b91-b4c7-b534d5120661", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ddb9fbe-b2ae-4b91-b4c7-b534d5120661/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                "textField": "momJobNumber",
                "valueField": "id",
                "idField": "id",
                "helpId": "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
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
            "id": "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5f25e3d3-ec30-4607-8bd7-f7b013ee1661", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5f25e3d3-ec30-4607-8bd7-f7b013ee1661/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                "textField": "momPartsDrawingNumber",
                "valueField": "id",
                "idField": "id",
                "helpId": "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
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
            "id": "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b970d9cf-a349-4b83-9ed4-dfbb23545c9d", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b970d9cf-a349-4b83-9ed4-dfbb23545c9d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingName",
                "textField": "momJobNumber",
                "valueField": "id",
                "idField": "id",
                "helpId": "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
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
            "id": "1f3bc044-5269-4901-9329-0435ddf8c9ba",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1f3bc044-5269-4901-9329-0435ddf8c9ba", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1f3bc044-5269-4901-9329-0435ddf8c9ba/placeHolder", this.lang, ""),
            "control": {"id":"1f3bc044-5269-4901-9329-0435ddf8c9ba","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDocumentTime","endFieldCode":"MomDocumentTime","className":"","returnFormat":"yyyy-MM-dd"}
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'Returnstore-LJTKWH-9513682922',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }

    @NgSubscription({
        name: 'savecaogao',
        token: 'Returnstore-LJTKWH-9513686630',
    })
    public savecaogao(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Filter1.call(this, eventArgs);
    }
}