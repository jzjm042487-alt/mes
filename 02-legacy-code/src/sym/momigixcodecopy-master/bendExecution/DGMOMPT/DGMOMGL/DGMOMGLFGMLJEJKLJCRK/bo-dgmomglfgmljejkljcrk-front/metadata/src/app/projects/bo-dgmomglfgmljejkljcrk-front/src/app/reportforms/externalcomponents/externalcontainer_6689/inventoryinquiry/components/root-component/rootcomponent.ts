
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
import { Externalcontainer6689inventoryinquiryEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Externalcontainer6689inventoryinquiryRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBRepository } from '../../models/dgmomglsymljcrkbbrepository';
import { Externalcontainer6689inventoryinquiryLangService } from '../../lang/lang-pipe';

import { Externalcontainer6689inventoryinquiryRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Externalcontainer6689inventoryinquiryRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Externalcontainer6689inventoryinquiryRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Externalcontainer6689inventoryinquiryLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Externalcontainer6689inventoryinquirySearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Externalcontainer6689inventoryinquiryRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Externalcontainer6689inventoryinquiryAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Externalcontainer6689inventoryinquiryView1Handler } from '../../viewmodels/handlers/view1handler';
import { Externalcontainer6689inventoryinquiryEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Externalcontainer6689inventoryinquiryRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Externalcontainer6689inventoryinquiryFilter1Handler } from '../../viewmodels/handlers/filter1handler';
import { Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBProxy } from '../../models/dgmomglsymljcrkbbproxy';

@Component({
    selector: 'app-inventoryinquirybgyacomponentinventoryinquiryrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'InventoryInquiry-bgya-component_inventoryinquiry_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBRepository },
        Externalcontainer6689inventoryinquiryLangService,
        { provide: NAMESPACE, useValue: 'InventoryInquiry-bgya-component_inventoryinquiry' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Externalcontainer6689inventoryinquiryRootViewmodelForm },
        { provide: StateMachine, useClass: Externalcontainer6689inventoryinquiryRootViewmodelStateMachine },
        { provide: UIState, useClass: Externalcontainer6689inventoryinquiryRootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'ee5518b2-a037-4c60-a1ac-8f58adb7c892' },
        Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBProxy,
        Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBRepository,
        { provide: ViewModel, useClass: Externalcontainer6689inventoryinquiryRootViewmodel },
        { provide: Declaration, useClass: Externalcontainer6689inventoryinquiryEventDeclaration },
        { provide: TranslateToken, useExisting: Externalcontainer6689inventoryinquiryLangService },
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

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquirySearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer6689inventoryinquiryFilter1Handler, multi: true },
        ]
})
export class Externalcontainer6689inventoryinquiryRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Externalcontainer6689inventoryinquiryRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Externalcontainer6689inventoryinquiryLangService,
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
        "text": this.langService.transform("externalcontainer_6689_inventoryinquiry_button-add", this.lang, "新增"),
        "resourceId": "externalcontainer_6689_inventoryinquiry_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("externalcontainer_6689_inventoryinquiry_button-edit", this.lang, "编辑"),
        "resourceId": "externalcontainer_6689_inventoryinquiry_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("externalcontainer_6689_inventoryinquiry_button-view", this.lang, "查看"),
        "resourceId": "externalcontainer_6689_inventoryinquiry_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("externalcontainer_6689_inventoryinquiry_button-delete", this.lang, "删除"),
        "resourceId": "externalcontainer_6689_inventoryinquiry_button-delete",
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
        'button-add': false,
        'button-edit': false,
        'button-view': false,
        'button-delete': false,
    };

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
    SectionqueryschemesectionMainTitle = this.langService.transform("externalcontainer_6689_inventoryinquiry_Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("externalcontainer_6689_inventoryinquiry_Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("externalcontainer_6689_inventoryinquiry_query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "ea0a5704-b301-41e8-bf2d-b923f4e3d2f1",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/ea0a5704-b301-41e8-bf2d-b923f4e3d2f1", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/ea0a5704-b301-41e8-bf2d-b923f4e3d2f1/placeHolder", this.lang, ""),
            "control": {"id":"ea0a5704-b301-41e8-bf2d-b923f4e3d2f1","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "b8b352c1-566b-4363-93bc-a125aeb962f5",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/b8b352c1-566b-4363-93bc-a125aeb962f5", this.lang, "版本"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/b8b352c1-566b-4363-93bc-a125aeb962f5/placeHolder", this.lang, ""),
            "control": {"id":"b8b352c1-566b-4363-93bc-a125aeb962f5","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9", this.lang, "仓库id"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9/placeHolder", this.lang, ""),
            "control": {"id":"2f2df651-8376-43ca-b2b7-a20306bd6cb9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6e6c5a15-6d0f-418a-9e16-8bac633b6a55",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/6e6c5a15-6d0f-418a-9e16-8bac633b6a55", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/6e6c5a15-6d0f-418a-9e16-8bac633b6a55/placeHolder", this.lang, ""),
            "control": {"id":"6e6c5a15-6d0f-418a-9e16-8bac633b6a55","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c033c5c7-f15b-4571-93f8-2d0d357346ed",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c033c5c7-f15b-4571-93f8-2d0d357346ed", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c033c5c7-f15b-4571-93f8-2d0d357346ed/placeHolder", this.lang, ""),
            "control": {"id":"c033c5c7-f15b-4571-93f8-2d0d357346ed","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c42762c5-a08f-48c9-9d30-9df3408cac8f",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c42762c5-a08f-48c9-9d30-9df3408cac8f", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c42762c5-a08f-48c9-9d30-9df3408cac8f/placeHolder", this.lang, ""),
            "control": {"id":"c42762c5-a08f-48c9-9d30-9df3408cac8f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2d026127-62e0-4b7c-b757-aa713ac7482f",
            "labelCode": "MomReservoirArea.MomReservoirArea",
            "code": "MomReservoirArea",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f", this.lang, "库区id"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f/placeHolder", this.lang, ""),
            "control": {"id":"2d026127-62e0-4b7c-b757-aa713ac7482f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "15280a95-11e0-4a4c-82c4-d54d12118a9e",
            "labelCode": "MomReservoirArea.MomReservoirArea_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/15280a95-11e0-4a4c-82c4-d54d12118a9e", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/15280a95-11e0-4a4c-82c4-d54d12118a9e/placeHolder", this.lang, ""),
            "control": {"id":"15280a95-11e0-4a4c-82c4-d54d12118a9e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3dfab183-6b1d-498a-b9f1-8826b03e628c",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/3dfab183-6b1d-498a-b9f1-8826b03e628c", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/3dfab183-6b1d-498a-b9f1-8826b03e628c/placeHolder", this.lang, ""),
            "control": {"id":"3dfab183-6b1d-498a-b9f1-8826b03e628c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f0e58da9-86ef-4bf6-9885-8baf7c0ddd80",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/f0e58da9-86ef-4bf6-9885-8baf7c0ddd80", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/f0e58da9-86ef-4bf6-9885-8baf7c0ddd80/placeHolder", this.lang, ""),
            "control": {"id":"f0e58da9-86ef-4bf6-9885-8baf7c0ddd80","controltype":"text","require":false,"className":""}
        },
        {
            "id": "49b0e32c-8def-40a9-b0ed-aa8b46db1152",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/49b0e32c-8def-40a9-b0ed-aa8b46db1152/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
        },
        {
            "id": "c130bc53-01e1-48f9-b388-e56882a1e678",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678", this.lang, "入库货位"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678/placeHolder", this.lang, ""),
            "control": {"id":"c130bc53-01e1-48f9-b388-e56882a1e678","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7253a9ac-4e03-423b-9106-ddf92e11bcd3",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/7253a9ac-4e03-423b-9106-ddf92e11bcd3", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/7253a9ac-4e03-423b-9106-ddf92e11bcd3/placeHolder", this.lang, ""),
            "control": {"id":"7253a9ac-4e03-423b-9106-ddf92e11bcd3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a853a6da-206e-460d-844f-983722c7dd59",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/a853a6da-206e-460d-844f-983722c7dd59", this.lang, "货位"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/a853a6da-206e-460d-844f-983722c7dd59/placeHolder", this.lang, ""),
            "control": {"id":"a853a6da-206e-460d-844f-983722c7dd59","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8defe892-1072-4537-912a-73e1b8c61347",
            "labelCode": "MomProductionPlan.MomProductionPlan",
            "code": "MomProductionPlan",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347", this.lang, "生产计划id"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347/placeHolder", this.lang, ""),
            "control": {"id":"8defe892-1072-4537-912a-73e1b8c61347","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7491a43b-a486-4e45-89cb-4409b9e1d108",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/7491a43b-a486-4e45-89cb-4409b9e1d108", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/7491a43b-a486-4e45-89cb-4409b9e1d108/placeHolder", this.lang, ""),
            "control": {"id":"7491a43b-a486-4e45-89cb-4409b9e1d108","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86", this.lang, "工号"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86/placeHolder", this.lang, ""),
            "control": {"id":"2c420f1f-3eb8-42b3-b159-b4e0d3ef2d86","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c0522179-0e8f-4995-b51e-a07d6770577c",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c0522179-0e8f-4995-b51e-a07d6770577c", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c0522179-0e8f-4995-b51e-a07d6770577c/placeHolder", this.lang, ""),
            "control": {"id":"c0522179-0e8f-4995-b51e-a07d6770577c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "16de1341-32f4-43e2-b86e-0c4107ca2ae5",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/16de1341-32f4-43e2-b86e-0c4107ca2ae5", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/16de1341-32f4-43e2-b86e-0c4107ca2ae5/placeHolder", this.lang, ""),
            "control": {"id":"16de1341-32f4-43e2-b86e-0c4107ca2ae5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
            "labelCode": "MomPartList.MomPartList",
            "code": "MomPartList",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5", this.lang, "零件清单id"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5/placeHolder", this.lang, ""),
            "control": {"id":"aa137326-0e36-45dd-b365-4e1b7ad4a8c5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fc5d8293-6daa-41cc-8ee4-0ddba80f42eb",
            "labelCode": "MomPartList.MomPartList_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/fc5d8293-6daa-41cc-8ee4-0ddba80f42eb", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/fc5d8293-6daa-41cc-8ee4-0ddba80f42eb/placeHolder", this.lang, ""),
            "control": {"id":"fc5d8293-6daa-41cc-8ee4-0ddba80f42eb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "11d4f255-4529-43e9-bc84-574e7fe9c86e",
            "labelCode": "MomPartList.MomPartList_Farm",
            "code": "Farm",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/11d4f255-4529-43e9-bc84-574e7fe9c86e", this.lang, "出产车间"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/11d4f255-4529-43e9-bc84-574e7fe9c86e/placeHolder", this.lang, ""),
            "control": {"id":"11d4f255-4529-43e9-bc84-574e7fe9c86e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eacfae3d-4228-4390-be0a-93aad16ea180",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/eacfae3d-4228-4390-be0a-93aad16ea180", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/eacfae3d-4228-4390-be0a-93aad16ea180/placeHolder", this.lang, ""),
            "control": {"id":"eacfae3d-4228-4390-be0a-93aad16ea180","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a/placeHolder", this.lang, ""),
            "control": {"id":"70753c98-1aa7-4a6b-a6b3-b3d8a21e4f7a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9fef42db-608c-4a72-8592-40b2ceb1621d",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/9fef42db-608c-4a72-8592-40b2ceb1621d", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/9fef42db-608c-4a72-8592-40b2ceb1621d/placeHolder", this.lang, ""),
            "control": {"id":"9fef42db-608c-4a72-8592-40b2ceb1621d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5dc75c29-1eef-45aa-badb-13295253f5dc",
            "labelCode": "MomPartList.MomPartList_Qty",
            "code": "Qty",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/5dc75c29-1eef-45aa-badb-13295253f5dc", this.lang, "数量"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/5dc75c29-1eef-45aa-badb-13295253f5dc/placeHolder", this.lang, ""),
            "control": {"id":"5dc75c29-1eef-45aa-badb-13295253f5dc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1549ad05-8660-4f25-83ca-4f1734b60332",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/1549ad05-8660-4f25-83ca-4f1734b60332", this.lang, "材料"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/1549ad05-8660-4f25-83ca-4f1734b60332/placeHolder", this.lang, ""),
            "control": {"id":"1549ad05-8660-4f25-83ca-4f1734b60332","controltype":"text","require":false,"className":""}
        },
        {
            "id": "109b76e2-7130-4f83-9307-1cb5b6f5d098",
            "labelCode": "MomPartList.MomPartList_SingleWeight",
            "code": "SingleWeight",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/109b76e2-7130-4f83-9307-1cb5b6f5d098", this.lang, "单重"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/109b76e2-7130-4f83-9307-1cb5b6f5d098/placeHolder", this.lang, ""),
            "control": {"id":"109b76e2-7130-4f83-9307-1cb5b6f5d098","controltype":"text","require":false,"className":""}
        },
        {
            "id": "951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e",
            "labelCode": "MomPartList.MomPartList_Diameter",
            "code": "Diameter",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e", this.lang, "直径"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e/placeHolder", this.lang, ""),
            "control": {"id":"951667e3-7e4a-4ef2-acb8-a1d2d3e16d2e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e71e7ed2-4a00-4a84-aa93-1a450e8da6a5",
            "labelCode": "MomPartList.MomPartList_WallThick",
            "code": "WallThick",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/e71e7ed2-4a00-4a84-aa93-1a450e8da6a5", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/e71e7ed2-4a00-4a84-aa93-1a450e8da6a5/placeHolder", this.lang, ""),
            "control": {"id":"e71e7ed2-4a00-4a84-aa93-1a450e8da6a5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7e000ec0-9965-4e37-a9d0-9587b52bcd79",
            "labelCode": "MomPartList.MomPartList_Len",
            "code": "Len",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/7e000ec0-9965-4e37-a9d0-9587b52bcd79", this.lang, "长度"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/7e000ec0-9965-4e37-a9d0-9587b52bcd79/placeHolder", this.lang, ""),
            "control": {"id":"7e000ec0-9965-4e37-a9d0-9587b52bcd79","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6267c4b6-8a15-44e9-b0dc-53f681be137f",
            "labelCode": "MomPartList.MomPartList_Width",
            "code": "Width",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/6267c4b6-8a15-44e9-b0dc-53f681be137f", this.lang, "宽度"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/6267c4b6-8a15-44e9-b0dc-53f681be137f/placeHolder", this.lang, ""),
            "control": {"id":"6267c4b6-8a15-44e9-b0dc-53f681be137f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "305a0e86-95dc-481d-9e62-7b31b653f765",
            "labelCode": "MomPartList.MomPartList_Height",
            "code": "Height",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/305a0e86-95dc-481d-9e62-7b31b653f765", this.lang, "高度"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/305a0e86-95dc-481d-9e62-7b31b653f765/placeHolder", this.lang, ""),
            "control": {"id":"305a0e86-95dc-481d-9e62-7b31b653f765","controltype":"text","require":false,"className":""}
        },
        {
            "id": "049e21c6-4638-462b-b302-9bce69bd8562",
            "labelCode": "MomPartList.MomPartList_BlankSize",
            "code": "BlankSize",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/049e21c6-4638-462b-b302-9bce69bd8562", this.lang, "下料尺寸"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/049e21c6-4638-462b-b302-9bce69bd8562/placeHolder", this.lang, ""),
            "control": {"id":"049e21c6-4638-462b-b302-9bce69bd8562","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b3137644-c18b-4df9-93ab-fb614fc227c1",
            "labelCode": "MomPartList.MomPartList_RouteLine",
            "code": "RouteLine",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/b3137644-c18b-4df9-93ab-fb614fc227c1", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/b3137644-c18b-4df9-93ab-fb614fc227c1/placeHolder", this.lang, ""),
            "control": {"id":"b3137644-c18b-4df9-93ab-fb614fc227c1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "37f538d0-fca7-46ff-b4f1-8c8f514b8996",
            "labelCode": "MomPartList.MomPartList_Thick",
            "code": "Thick",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/37f538d0-fca7-46ff-b4f1-8c8f514b8996", this.lang, "厚度"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/37f538d0-fca7-46ff-b4f1-8c8f514b8996/placeHolder", this.lang, ""),
            "control": {"id":"37f538d0-fca7-46ff-b4f1-8c8f514b8996","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"63caf5b3-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63caf5b3-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"63caf5b3-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "63caf5b3-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"63caf5b3-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63caf5b3-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/63caf5b3-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"63caf5b3-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "fb28562c-cea4-4a98-9e3e-92fe7a0b95e7",
            "labelCode": "MomBoxNo",
            "code": "MomBoxNo",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/fb28562c-cea4-4a98-9e3e-92fe7a0b95e7", this.lang, "箱号"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/fb28562c-cea4-4a98-9e3e-92fe7a0b95e7/placeHolder", this.lang, ""),
            "control": {"id":"fb28562c-cea4-4a98-9e3e-92fe7a0b95e7","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "c033c5c7-f15b-4571-93f8-2d0d357346ed",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c033c5c7-f15b-4571-93f8-2d0d357346ed", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/c033c5c7-f15b-4571-93f8-2d0d357346ed/placeHolder", this.lang, ""),
            "control": {"id":"c033c5c7-f15b-4571-93f8-2d0d357346ed","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eacfae3d-4228-4390-be0a-93aad16ea180",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/eacfae3d-4228-4390-be0a-93aad16ea180", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/eacfae3d-4228-4390-be0a-93aad16ea180/placeHolder", this.lang, ""),
            "control": {"id":"eacfae3d-4228-4390-be0a-93aad16ea180","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "9fef42db-608c-4a72-8592-40b2ceb1621d",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/9fef42db-608c-4a72-8592-40b2ceb1621d", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/9fef42db-608c-4a72-8592-40b2ceb1621d/placeHolder", this.lang, ""),
            "control": {"id":"9fef42db-608c-4a72-8592-40b2ceb1621d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1549ad05-8660-4f25-83ca-4f1734b60332",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/1549ad05-8660-4f25-83ca-4f1734b60332", this.lang, "材料"),
            "placeHolder": this.langService.transform("externalcontainer_6689_inventoryinquiry_QueryScheme/query-scheme-1/1549ad05-8660-4f25-83ca-4f1734b60332/placeHolder", this.lang, ""),
            "control": {"id":"1549ad05-8660-4f25-83ca-4f1734b60332","controltype":"text","require":false,"className":""}
        }]
                
                
}