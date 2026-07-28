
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
import { DGMOMGLLJJCKGLKCMXRepository } from '../../models/dgmomglljjckglkcmxrepository';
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
import { DGMOMGLLJJCKGLKCMXProxy } from '../../models/dgmomglljjckglkcmxproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLLJJCKGLKCMXRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        DGMOMGLLJJCKGLKCMXProxy,
        DGMOMGLLJJCKGLKCMXRepository,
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
        { provide: FORM_ID, useValue: "f05f769a-bd18-4ac9-af8e-de74788ccb06" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Filter1Handler, multi: true },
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
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-view': !this.viewModel.stateMachine['canView'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': false,
            'button-edit': false,
            'button-view': false,
            'button-delete': false,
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

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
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
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "d105c964-a117-4897-9fbd-e977d9ef59f9",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d105c964-a117-4897-9fbd-e977d9ef59f9", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d105c964-a117-4897-9fbd-e977d9ef59f9/placeHolder", this.lang, ""),
            "control": {"id":"d105c964-a117-4897-9fbd-e977d9ef59f9","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1fa8d9f1-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"1fa8d9f1-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "1fa8d9f1-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"1fa8d9f1-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1fa8d9f1-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1fa8d9f1-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"1fa8d9f1-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "a2096715-5091-4b1c-b0df-fcd1d3aa6f89",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a2096715-5091-4b1c-b0df-fcd1d3aa6f89", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a2096715-5091-4b1c-b0df-fcd1d3aa6f89/placeHolder", this.lang, ""),
            "control": {"id":"a2096715-5091-4b1c-b0df-fcd1d3aa6f89","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4ad8a3dc-2360-45c2-b6d4-3c8a08123e61",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "420cb852-4799-4aac-aab4-e4d7a88e2d53",
            "labelCode": "Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/420cb852-4799-4aac-aab4-e4d7a88e2d53", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/420cb852-4799-4aac-aab4-e4d7a88e2d53/placeHolder", this.lang, ""),
            "control": {"id":"420cb852-4799-4aac-aab4-e4d7a88e2d53","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f990b703-8368-4675-a009-c1c9e052174e",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e", this.lang, "仓库id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e/placeHolder", this.lang, ""),
            "control": {"id":"f990b703-8368-4675-a009-c1c9e052174e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b0699108-6dbc-4359-afcd-b3411c75276e",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0699108-6dbc-4359-afcd-b3411c75276e", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0699108-6dbc-4359-afcd-b3411c75276e/placeHolder", this.lang, ""),
            "control": {"id":"b0699108-6dbc-4359-afcd-b3411c75276e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f9b26150-5819-434d-8bc7-991a4b3f2d54",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9b26150-5819-434d-8bc7-991a4b3f2d54", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9b26150-5819-434d-8bc7-991a4b3f2d54/placeHolder", this.lang, ""),
            "control": {"id":"f9b26150-5819-434d-8bc7-991a4b3f2d54","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7910d2a7-c50f-41c3-b61d-c2753e3816fe",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7910d2a7-c50f-41c3-b61d-c2753e3816fe", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7910d2a7-c50f-41c3-b61d-c2753e3816fe/placeHolder", this.lang, ""),
            "control": {"id":"7910d2a7-c50f-41c3-b61d-c2753e3816fe","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31",
            "labelCode": "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31/placeHolder", this.lang, ""),
            "control": {"id":"f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31","controltype":"text","require":false,"className":""}
        },
        {
            "id": "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId",
            "code": "MomReservoirAreaId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0", this.lang, "库区id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0/placeHolder", this.lang, ""),
            "control": {"id":"927b8e43-bbf5-44c7-b26d-0db3d279f4c0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cc90cf0f-3662-484b-b794-ff9677b15c8e",
            "labelCode": "MomMaterialId.MomMaterialId",
            "code": "MomMaterialId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e", this.lang, "物料信息id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e/placeHolder", this.lang, ""),
            "control": {"id":"cc90cf0f-3662-484b-b794-ff9677b15c8e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8b5b88a3-097c-4876-86df-ff20ca71c498",
            "labelCode": "MomGoodsAllocationId.MomGoodsAllocationId",
            "code": "MomGoodsAllocationId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498", this.lang, "货位id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498/placeHolder", this.lang, ""),
            "control": {"id":"8b5b88a3-097c-4876-86df-ff20ca71c498","controltype":"text","require":false,"className":""}
        },
        {
            "id": "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
            "labelCode": "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/531cb7d0-4d6e-4f79-89d8-0a0f45ad1602", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/531cb7d0-4d6e-4f79-89d8-0a0f45ad1602/placeHolder", this.lang, ""),
            "control": {"id":"531cb7d0-4d6e-4f79-89d8-0a0f45ad1602","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8eea22e7-1615-4e5a-9e79-ad63d4cda56a", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8eea22e7-1615-4e5a-9e79-ad63d4cda56a/placeHolder", this.lang, ""),
            "control": {"id":"8eea22e7-1615-4e5a-9e79-ad63d4cda56a","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "b0699108-6dbc-4359-afcd-b3411c75276e",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0699108-6dbc-4359-afcd-b3411c75276e", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0699108-6dbc-4359-afcd-b3411c75276e/placeHolder", this.lang, ""),
            "control": {"id":"b0699108-6dbc-4359-afcd-b3411c75276e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "531cb7d0-4d6e-4f79-89d8-0a0f45ad1602",
            "labelCode": "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/531cb7d0-4d6e-4f79-89d8-0a0f45ad1602", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/531cb7d0-4d6e-4f79-89d8-0a0f45ad1602/placeHolder", this.lang, ""),
            "control": {"id":"531cb7d0-4d6e-4f79-89d8-0a0f45ad1602","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8eea22e7-1615-4e5a-9e79-ad63d4cda56a",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8eea22e7-1615-4e5a-9e79-ad63d4cda56a", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8eea22e7-1615-4e5a-9e79-ad63d4cda56a/placeHolder", this.lang, ""),
            "control": {"id":"8eea22e7-1615-4e5a-9e79-ad63d4cda56a","controltype":"text","require":false}
        }]
                
                
}