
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
        { provide: FORM_ID, useValue: "8b0b024e-b992-42ff-8652-57a73513db24" },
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
            "id": "7b063135-21fd-4463-aada-6e762c479b10",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7b063135-21fd-4463-aada-6e762c479b10", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7b063135-21fd-4463-aada-6e762c479b10/placeHolder", this.lang, ""),
            "control": {"id":"7b063135-21fd-4463-aada-6e762c479b10","controltype":"text","require":false,"className":""}
        },
        {
            "id": "974278b3-47c3-45f4-a567-cbd01a15e75c",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/974278b3-47c3-45f4-a567-cbd01a15e75c", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/974278b3-47c3-45f4-a567-cbd01a15e75c/placeHolder", this.lang, ""),
            "control": {"id":"974278b3-47c3-45f4-a567-cbd01a15e75c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "cf0d3123-0b5f-4efd-8014-0d668ca63227",
            "labelCode": "MomlnOrOutBoundId.MomlnOrOutBoundId",
            "code": "MomlnOrOutBoundId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227", this.lang, "出入库明细id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227/placeHolder", this.lang, ""),
            "control": {"id":"cf0d3123-0b5f-4efd-8014-0d668ca63227","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c63cd4ed-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"c63cd4ed-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "c63cd4ed-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"c63cd4ed-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c63cd4ed-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c63cd4ed-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"c63cd4ed-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "af5770d8-1bd6-4434-9259-46b8ce248d57",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/af5770d8-1bd6-4434-9259-46b8ce248d57", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/af5770d8-1bd6-4434-9259-46b8ce248d57/placeHolder", this.lang, ""),
            "control": {"id":"af5770d8-1bd6-4434-9259-46b8ce248d57","controltype":"text","require":false,"className":""}
        },
        {
            "id": "724dc64d-b099-4f8a-83c3-c1460a401e5f",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "402629e7-a95e-4729-bb59-27b9f521a590",
            "labelCode": "Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/402629e7-a95e-4729-bb59-27b9f521a590", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/402629e7-a95e-4729-bb59-27b9f521a590/placeHolder", this.lang, ""),
            "control": {"id":"402629e7-a95e-4729-bb59-27b9f521a590","controltype":"text","require":false,"className":""}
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
            "id": "e07f72d0-cc03-494e-8739-d5c724a222ba",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e07f72d0-cc03-494e-8739-d5c724a222ba", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e07f72d0-cc03-494e-8739-d5c724a222ba/placeHolder", this.lang, ""),
            "control": {"id":"e07f72d0-cc03-494e-8739-d5c724a222ba","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6a96a972-9d25-4c4d-8650-5837817bffb9",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6a96a972-9d25-4c4d-8650-5837817bffb9", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6a96a972-9d25-4c4d-8650-5837817bffb9/placeHolder", this.lang, ""),
            "control": {"id":"6a96a972-9d25-4c4d-8650-5837817bffb9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "146933a0-df72-408b-9bed-9901e249cd04",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/146933a0-df72-408b-9bed-9901e249cd04", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/146933a0-df72-408b-9bed-9901e249cd04/placeHolder", this.lang, ""),
            "control": {"id":"146933a0-df72-408b-9bed-9901e249cd04","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0499a807-ebb4-4462-8345-e8f6fdc67de0",
            "labelCode": "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0499a807-ebb4-4462-8345-e8f6fdc67de0", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0499a807-ebb4-4462-8345-e8f6fdc67de0/placeHolder", this.lang, ""),
            "control": {"id":"0499a807-ebb4-4462-8345-e8f6fdc67de0","controltype":"text","require":false,"className":""}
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
            "id": "b526ec84-0079-4f61-aea2-4316f2cd738f",
            "labelCode": "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b526ec84-0079-4f61-aea2-4316f2cd738f", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b526ec84-0079-4f61-aea2-4316f2cd738f/placeHolder", this.lang, ""),
            "control": {"id":"b526ec84-0079-4f61-aea2-4316f2cd738f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "568360d1-855f-4ebb-a70a-e8d46cf289c5",
            "labelCode": "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/568360d1-855f-4ebb-a70a-e8d46cf289c5", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/568360d1-855f-4ebb-a70a-e8d46cf289c5/placeHolder", this.lang, ""),
            "control": {"id":"568360d1-855f-4ebb-a70a-e8d46cf289c5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1961cecc-1679-4704-9846-6f20c225b18e",
            "labelCode": "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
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
            "id": "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/42edc6ae-5134-4afe-a4a6-b5466e4e6439", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/42edc6ae-5134-4afe-a4a6-b5466e4e6439/placeHolder", this.lang, ""),
            "control": {"id":"42edc6ae-5134-4afe-a4a6-b5466e4e6439","controltype":"text","require":false,"className":""}
        },
        {
            "id": "61c59b86-4912-456c-ac41-61c26e946059",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/61c59b86-4912-456c-ac41-61c26e946059", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/61c59b86-4912-456c-ac41-61c26e946059/placeHolder", this.lang, ""),
            "control": {"id":"61c59b86-4912-456c-ac41-61c26e946059","controltype":"text","require":false,"className":""}
        },
        {
            "id": "513b777d-2832-4dd8-a701-c1c4b533665f",
            "labelCode": "MomMaterialId.MomMaterialId_MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/513b777d-2832-4dd8-a701-c1c4b533665f", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/513b777d-2832-4dd8-a701-c1c4b533665f/placeHolder", this.lang, ""),
            "control": {"id":"513b777d-2832-4dd8-a701-c1c4b533665f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ced8307f-ba02-4cee-998f-3adc70665428",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ced8307f-ba02-4cee-998f-3adc70665428", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ced8307f-ba02-4cee-998f-3adc70665428/placeHolder", this.lang, ""),
            "control": {"id":"ced8307f-ba02-4cee-998f-3adc70665428","controltype":"text","require":false,"className":""}
        },
        {
            "id": "89f85fe7-a067-4a47-bda8-f620f263aa0e",
            "labelCode": "MomMaterialId.MomMaterialId_MomPeriodValidity",
            "code": "MomPeriodValidity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/89f85fe7-a067-4a47-bda8-f620f263aa0e", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/89f85fe7-a067-4a47-bda8-f620f263aa0e/placeHolder", this.lang, ""),
            "control": {"id":"89f85fe7-a067-4a47-bda8-f620f263aa0e","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "0b15c793-b999-43e2-8fb0-8a98112f3b72",
            "labelCode": "MomMaterialId.MomMaterialId_MomUnit",
            "code": "MomUnit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0b15c793-b999-43e2-8fb0-8a98112f3b72", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0b15c793-b999-43e2-8fb0-8a98112f3b72/placeHolder", this.lang, ""),
            "control": {"id":"0b15c793-b999-43e2-8fb0-8a98112f3b72","controltype":"text","require":false,"className":""}
        },
        {
            "id": "28e03313-3bea-43b9-9053-bd9fe3770127",
            "labelCode": "MomMaterialId.MomMaterialId_MomQuantity",
            "code": "MomQuantity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/28e03313-3bea-43b9-9053-bd9fe3770127", this.lang, "数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/28e03313-3bea-43b9-9053-bd9fe3770127/placeHolder", this.lang, ""),
            "control": {"id":"28e03313-3bea-43b9-9053-bd9fe3770127","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "ae0d14dd-62df-4b76-abfc-e6fffcb13246",
            "labelCode": "MomMaterialId.MomMaterialId_MomOverdueTime",
            "code": "MomOverdueTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae0d14dd-62df-4b76-abfc-e6fffcb13246", this.lang, "超期时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae0d14dd-62df-4b76-abfc-e6fffcb13246/placeHolder", this.lang, ""),
            "control": {"id":"ae0d14dd-62df-4b76-abfc-e6fffcb13246","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "0758ac98-66d7-4d9a-b440-29fe3478b4cb",
            "labelCode": "MomMaterialId.MomMaterialId_MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0758ac98-66d7-4d9a-b440-29fe3478b4cb", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0758ac98-66d7-4d9a-b440-29fe3478b4cb/placeHolder", this.lang, ""),
            "control": {"id":"0758ac98-66d7-4d9a-b440-29fe3478b4cb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "accd3035-fbe4-4658-97b0-9fc1609786f2",
            "labelCode": "MomMaterialId.MomMaterialId_MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/accd3035-fbe4-4658-97b0-9fc1609786f2", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/accd3035-fbe4-4658-97b0-9fc1609786f2/placeHolder", this.lang, ""),
            "control": {"id":"accd3035-fbe4-4658-97b0-9fc1609786f2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "15f1a064-5e80-4cf0-a0d9-420775479b50",
            "labelCode": "MomMaterialId.MomMaterialId_MomDistributionTime",
            "code": "MomDistributionTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/15f1a064-5e80-4cf0-a0d9-420775479b50", this.lang, "发放时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/15f1a064-5e80-4cf0-a0d9-420775479b50/placeHolder", this.lang, ""),
            "control": {"id":"15f1a064-5e80-4cf0-a0d9-420775479b50","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "870fc968-4a80-46d5-9478-373d4c097d9e",
            "labelCode": "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
            "code": "MomInventoryUpperLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/870fc968-4a80-46d5-9478-373d4c097d9e", this.lang, "库存上限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/870fc968-4a80-46d5-9478-373d4c097d9e/placeHolder", this.lang, ""),
            "control": {"id":"870fc968-4a80-46d5-9478-373d4c097d9e","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "c602c934-aa83-4beb-be5d-7eddf24e4389",
            "labelCode": "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
            "code": "MomInventoryLowerLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c602c934-aa83-4beb-be5d-7eddf24e4389", this.lang, "库存下限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c602c934-aa83-4beb-be5d-7eddf24e4389/placeHolder", this.lang, ""),
            "control": {"id":"c602c934-aa83-4beb-be5d-7eddf24e4389","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "5098bd19-6472-407b-8bd9-92cdf54794a2",
            "labelCode": "MomMaterialId.MomMaterialId_MomStandardBakingTime",
            "code": "MomStandardBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5098bd19-6472-407b-8bd9-92cdf54794a2", this.lang, "标准烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5098bd19-6472-407b-8bd9-92cdf54794a2/placeHolder", this.lang, ""),
            "control": {"id":"5098bd19-6472-407b-8bd9-92cdf54794a2","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "fcbaf038-59e1-43cb-87e6-766d1b7fd403",
            "labelCode": "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
            "code": "MomBakingTimeUpperLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fcbaf038-59e1-43cb-87e6-766d1b7fd403", this.lang, "烘焙时间上限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fcbaf038-59e1-43cb-87e6-766d1b7fd403/placeHolder", this.lang, ""),
            "control": {"id":"fcbaf038-59e1-43cb-87e6-766d1b7fd403","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "c0d8dece-c676-4ca9-8930-d1d5bf69d38c",
            "labelCode": "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
            "code": "MomBakingTimeLowerLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c0d8dece-c676-4ca9-8930-d1d5bf69d38c", this.lang, "烘焙时间下限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c0d8dece-c676-4ca9-8930-d1d5bf69d38c/placeHolder", this.lang, ""),
            "control": {"id":"c0d8dece-c676-4ca9-8930-d1d5bf69d38c","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "51eae341-d8d9-48ba-92d3-603b43c01bad",
            "labelCode": "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
            "code": "MomStandardBakingTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/51eae341-d8d9-48ba-92d3-603b43c01bad", this.lang, "标准烘焙温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/51eae341-d8d9-48ba-92d3-603b43c01bad/placeHolder", this.lang, ""),
            "control": {"id":"51eae341-d8d9-48ba-92d3-603b43c01bad","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "f1c4cf3d-d307-4633-bc81-3ed311f14c12",
            "labelCode": "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
            "code": "MomUpperLimitOfBakingTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f1c4cf3d-d307-4633-bc81-3ed311f14c12", this.lang, "烘焙温度上限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f1c4cf3d-d307-4633-bc81-3ed311f14c12/placeHolder", this.lang, ""),
            "control": {"id":"f1c4cf3d-d307-4633-bc81-3ed311f14c12","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "067d4387-784c-4673-991e-1dd49f763de6",
            "labelCode": "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
            "code": "MomLowerLimitOfBakingTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/067d4387-784c-4673-991e-1dd49f763de6", this.lang, "烘焙温度下限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/067d4387-784c-4673-991e-1dd49f763de6/placeHolder", this.lang, ""),
            "control": {"id":"067d4387-784c-4673-991e-1dd49f763de6","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "d4f33f10-446d-427a-9fa7-3162cfb7075d",
            "labelCode": "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
            "code": "MomRegularMaximumBakingTimes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d4f33f10-446d-427a-9fa7-3162cfb7075d", this.lang, "常规最大烘焙次数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d4f33f10-446d-427a-9fa7-3162cfb7075d/placeHolder", this.lang, ""),
            "control": {"id":"d4f33f10-446d-427a-9fa7-3162cfb7075d","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "813a9ccf-2c60-493e-bdc3-d68c46a1b67c",
            "labelCode": "MomMaterialId.MomMaterialId_MomIsNuclearPower",
            "code": "MomIsNuclearPower",
            "name": this.langService.transform("QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c", this.lang, "是否核电"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c/control/enumValues/0", this.lang, "否")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c/control/enumValues/1", this.lang, "是")
                    }]
            }
        },
        {
            "id": "58fcaa25-33a3-440b-9eef-be765c879911",
            "labelCode": "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
            "code": "MomNuclearPowerMaxBakingTimes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/58fcaa25-33a3-440b-9eef-be765c879911", this.lang, "核电最大烘焙次数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/58fcaa25-33a3-440b-9eef-be765c879911/placeHolder", this.lang, ""),
            "control": {"id":"58fcaa25-33a3-440b-9eef-be765c879911","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "bdbc132f-4373-49b0-ba13-ed59a223c847",
            "labelCode": "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
            "code": "MomOutboundTimeLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bdbc132f-4373-49b0-ba13-ed59a223c847", this.lang, "出库时长限制"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bdbc132f-4373-49b0-ba13-ed59a223c847/placeHolder", this.lang, ""),
            "control": {"id":"bdbc132f-4373-49b0-ba13-ed59a223c847","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "8db82204-e931-44fa-a418-a35e652983f6",
            "labelCode": "MomMaterialId.MomMaterialId_MomIsSpecialUse",
            "code": "MomIsSpecialUse",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6", this.lang, "是否专用"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6/control/enumValues/0", this.lang, "否")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6/control/enumValues/1", this.lang, "是")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "61c59b86-4912-456c-ac41-61c26e946059",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/61c59b86-4912-456c-ac41-61c26e946059", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/61c59b86-4912-456c-ac41-61c26e946059/placeHolder", this.lang, ""),
            "control": {"id":"61c59b86-4912-456c-ac41-61c26e946059","controltype":"text","require":false,"className":""}
        },
        {
            "id": "42edc6ae-5134-4afe-a4a6-b5466e4e6439",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/42edc6ae-5134-4afe-a4a6-b5466e4e6439", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/42edc6ae-5134-4afe-a4a6-b5466e4e6439/placeHolder", this.lang, ""),
            "control": {"id":"42edc6ae-5134-4afe-a4a6-b5466e4e6439","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ced8307f-ba02-4cee-998f-3adc70665428",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ced8307f-ba02-4cee-998f-3adc70665428", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ced8307f-ba02-4cee-998f-3adc70665428/placeHolder", this.lang, ""),
            "control": {"id":"ced8307f-ba02-4cee-998f-3adc70665428","controltype":"text","require":false,"className":""}
        },
        {
            "id": "513b777d-2832-4dd8-a701-c1c4b533665f",
            "labelCode": "MomMaterialId.MomMaterialId_MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/513b777d-2832-4dd8-a701-c1c4b533665f", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/513b777d-2832-4dd8-a701-c1c4b533665f/placeHolder", this.lang, ""),
            "control": {"id":"513b777d-2832-4dd8-a701-c1c4b533665f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e07f72d0-cc03-494e-8739-d5c724a222ba",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e07f72d0-cc03-494e-8739-d5c724a222ba", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e07f72d0-cc03-494e-8739-d5c724a222ba/placeHolder", this.lang, ""),
            "control": {"id":"e07f72d0-cc03-494e-8739-d5c724a222ba","controltype":"text","require":false,"className":""}
        }]
                
                
}