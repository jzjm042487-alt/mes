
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
import { Externalcontainer2751partslistinventoryEventDeclaration } from '../../events/event';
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

import { Externalcontainer2751partslistinventoryRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository } from '../../models/dgmomglsymljcrkbbrepository';
import { Externalcontainer2751partslistinventoryLangService } from '../../lang/lang-pipe';

import { Externalcontainer2751partslistinventoryRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Externalcontainer2751partslistinventoryRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Externalcontainer2751partslistinventoryRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Externalcontainer2751partslistinventoryLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Externalcontainer2751partslistinventorySearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Externalcontainer2751partslistinventoryRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Externalcontainer2751partslistinventoryAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Externalcontainer2751partslistinventoryView1Handler } from '../../viewmodels/handlers/view1handler';
import { Externalcontainer2751partslistinventoryEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Externalcontainer2751partslistinventoryRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Externalcontainer2751partslistinventoryFilter1Handler } from '../../viewmodels/handlers/filter1handler';
import { Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBProxy } from '../../models/dgmomglsymljcrkbbproxy';

@Component({
    selector: 'app-partslistinventoryihdacomponentpartslistinventoryrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartsListInventory-ihda-component_partslistinventory_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository },
        Externalcontainer2751partslistinventoryLangService,
        { provide: NAMESPACE, useValue: 'PartsListInventory-ihda-component_partslistinventory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Externalcontainer2751partslistinventoryRootViewmodelForm },
        { provide: StateMachine, useClass: Externalcontainer2751partslistinventoryRootViewmodelStateMachine },
        { provide: UIState, useClass: Externalcontainer2751partslistinventoryRootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'd29da968-5828-46ab-b2a0-151bee988185' },
        Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBProxy,
        Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository,
        { provide: ViewModel, useClass: Externalcontainer2751partslistinventoryRootViewmodel },
        { provide: Declaration, useClass: Externalcontainer2751partslistinventoryEventDeclaration },
        { provide: TranslateToken, useExisting: Externalcontainer2751partslistinventoryLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventorySearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2751partslistinventoryFilter1Handler, multi: true },
        ]
})
export class Externalcontainer2751partslistinventoryRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Externalcontainer2751partslistinventoryRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Externalcontainer2751partslistinventoryLangService,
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
        "text": this.langService.transform("externalcontainer_2751_partslistinventory_button-add", this.lang, "新增"),
        "resourceId": "externalcontainer_2751_partslistinventory_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("externalcontainer_2751_partslistinventory_button-edit", this.lang, "编辑"),
        "resourceId": "externalcontainer_2751_partslistinventory_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("externalcontainer_2751_partslistinventory_button-view", this.lang, "查看"),
        "resourceId": "externalcontainer_2751_partslistinventory_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("externalcontainer_2751_partslistinventory_button-delete", this.lang, "删除"),
        "resourceId": "externalcontainer_2751_partslistinventory_button-delete",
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
    SectionqueryschemesectionMainTitle = this.langService.transform("externalcontainer_2751_partslistinventory_Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("externalcontainer_2751_partslistinventory_Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("externalcontainer_2751_partslistinventory_query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "eb55f6e7-cafe-42d1-a293-0d11301d24c3",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/eb55f6e7-cafe-42d1-a293-0d11301d24c3", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/eb55f6e7-cafe-42d1-a293-0d11301d24c3/placeHolder", this.lang, ""),
            "control": {"id":"eb55f6e7-cafe-42d1-a293-0d11301d24c3","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5547f159-95c8-4049-a6c1-810257ae3257",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/5547f159-95c8-4049-a6c1-810257ae3257", this.lang, "版本"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/5547f159-95c8-4049-a6c1-810257ae3257/placeHolder", this.lang, ""),
            "control": {"id":"5547f159-95c8-4049-a6c1-810257ae3257","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9", this.lang, "仓库id"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9/placeHolder", this.lang, ""),
            "control": {"id":"2f2df651-8376-43ca-b2b7-a20306bd6cb9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "71de508b-34ea-421a-8431-cc76bfbaf4c4",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/71de508b-34ea-421a-8431-cc76bfbaf4c4", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/71de508b-34ea-421a-8431-cc76bfbaf4c4/placeHolder", this.lang, ""),
            "control": {"id":"71de508b-34ea-421a-8431-cc76bfbaf4c4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8a713e7-e6c0-4985-bd4a-ed76e5591ac9",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/a8a713e7-e6c0-4985-bd4a-ed76e5591ac9", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/a8a713e7-e6c0-4985-bd4a-ed76e5591ac9/placeHolder", this.lang, ""),
            "control": {"id":"a8a713e7-e6c0-4985-bd4a-ed76e5591ac9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "02e51dd3-5ad5-4ef6-92b1-07738180076a",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/02e51dd3-5ad5-4ef6-92b1-07738180076a", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/02e51dd3-5ad5-4ef6-92b1-07738180076a/placeHolder", this.lang, ""),
            "control": {"id":"02e51dd3-5ad5-4ef6-92b1-07738180076a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2d026127-62e0-4b7c-b757-aa713ac7482f",
            "labelCode": "MomReservoirArea.MomReservoirArea",
            "code": "MomReservoirArea",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f", this.lang, "库区id"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f/placeHolder", this.lang, ""),
            "control": {"id":"2d026127-62e0-4b7c-b757-aa713ac7482f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c92c6579-2204-4500-9385-3866d44682f8",
            "labelCode": "MomReservoirArea.MomReservoirArea_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/c92c6579-2204-4500-9385-3866d44682f8", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/c92c6579-2204-4500-9385-3866d44682f8/placeHolder", this.lang, ""),
            "control": {"id":"c92c6579-2204-4500-9385-3866d44682f8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "96bc908c-4b18-491b-a388-6e324ec9d544",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/96bc908c-4b18-491b-a388-6e324ec9d544", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/96bc908c-4b18-491b-a388-6e324ec9d544/placeHolder", this.lang, ""),
            "control": {"id":"96bc908c-4b18-491b-a388-6e324ec9d544","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8423a107-1b53-431d-b8f3-550e92841d0a",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/8423a107-1b53-431d-b8f3-550e92841d0a", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/8423a107-1b53-431d-b8f3-550e92841d0a/placeHolder", this.lang, ""),
            "control": {"id":"8423a107-1b53-431d-b8f3-550e92841d0a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f968a2fe-94ec-4e44-8c8d-917759d4a9cf",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f968a2fe-94ec-4e44-8c8d-917759d4a9cf/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
        },
        {
            "id": "c130bc53-01e1-48f9-b388-e56882a1e678",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678", this.lang, "入库货位"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678/placeHolder", this.lang, ""),
            "control": {"id":"c130bc53-01e1-48f9-b388-e56882a1e678","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5b4726bb-8047-430c-be49-8b7a8c188761",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/5b4726bb-8047-430c-be49-8b7a8c188761", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/5b4726bb-8047-430c-be49-8b7a8c188761/placeHolder", this.lang, ""),
            "control": {"id":"5b4726bb-8047-430c-be49-8b7a8c188761","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e70515c6-121e-4fee-aa46-5ac5fbf4b0e0",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/e70515c6-121e-4fee-aa46-5ac5fbf4b0e0", this.lang, "货位"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/e70515c6-121e-4fee-aa46-5ac5fbf4b0e0/placeHolder", this.lang, ""),
            "control": {"id":"e70515c6-121e-4fee-aa46-5ac5fbf4b0e0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8defe892-1072-4537-912a-73e1b8c61347",
            "labelCode": "MomProductionPlan.MomProductionPlan",
            "code": "MomProductionPlan",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347", this.lang, "生产计划id"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347/placeHolder", this.lang, ""),
            "control": {"id":"8defe892-1072-4537-912a-73e1b8c61347","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3c3081c1-d6ae-4ccd-9571-f38f8e2569d4",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/3c3081c1-d6ae-4ccd-9571-f38f8e2569d4", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/3c3081c1-d6ae-4ccd-9571-f38f8e2569d4/placeHolder", this.lang, ""),
            "control": {"id":"3c3081c1-d6ae-4ccd-9571-f38f8e2569d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3b1dcf4a-078e-4a76-a806-e09459f45fde",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/3b1dcf4a-078e-4a76-a806-e09459f45fde", this.lang, "工号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/3b1dcf4a-078e-4a76-a806-e09459f45fde/placeHolder", this.lang, ""),
            "control": {"id":"3b1dcf4a-078e-4a76-a806-e09459f45fde","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e285c885-1fe7-48ee-bd0a-c2fc344d0b15",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/e285c885-1fe7-48ee-bd0a-c2fc344d0b15", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/e285c885-1fe7-48ee-bd0a-c2fc344d0b15/placeHolder", this.lang, ""),
            "control": {"id":"e285c885-1fe7-48ee-bd0a-c2fc344d0b15","controltype":"text","require":false,"className":""}
        },
        {
            "id": "77060d23-2c4b-404c-8c6b-4e88759311de",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/77060d23-2c4b-404c-8c6b-4e88759311de", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/77060d23-2c4b-404c-8c6b-4e88759311de/placeHolder", this.lang, ""),
            "control": {"id":"77060d23-2c4b-404c-8c6b-4e88759311de","controltype":"text","require":false,"className":""}
        },
        {
            "id": "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
            "labelCode": "MomPartList.MomPartList",
            "code": "MomPartList",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5", this.lang, "零件清单id"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5/placeHolder", this.lang, ""),
            "control": {"id":"aa137326-0e36-45dd-b365-4e1b7ad4a8c5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f59893c3-5e6b-46c8-a7cf-b3039694001a",
            "labelCode": "MomPartList.MomPartList_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f59893c3-5e6b-46c8-a7cf-b3039694001a", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f59893c3-5e6b-46c8-a7cf-b3039694001a/placeHolder", this.lang, ""),
            "control": {"id":"f59893c3-5e6b-46c8-a7cf-b3039694001a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cee99903-f2a2-4a7f-bc1f-2729915ed0a2",
            "labelCode": "MomPartList.MomPartList_Farm",
            "code": "Farm",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/cee99903-f2a2-4a7f-bc1f-2729915ed0a2", this.lang, "出产车间"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/cee99903-f2a2-4a7f-bc1f-2729915ed0a2/placeHolder", this.lang, ""),
            "control": {"id":"cee99903-f2a2-4a7f-bc1f-2729915ed0a2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "39636742-6b17-4ac6-9280-bec1995263dc",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/39636742-6b17-4ac6-9280-bec1995263dc", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/39636742-6b17-4ac6-9280-bec1995263dc/placeHolder", this.lang, ""),
            "control": {"id":"39636742-6b17-4ac6-9280-bec1995263dc","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "90cc863e-531a-4909-bfb2-533e844aaaa3",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/90cc863e-531a-4909-bfb2-533e844aaaa3", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/90cc863e-531a-4909-bfb2-533e844aaaa3/placeHolder", this.lang, ""),
            "control": {"id":"90cc863e-531a-4909-bfb2-533e844aaaa3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "781b09eb-a6d2-42bb-9086-47694c2adb6a",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/781b09eb-a6d2-42bb-9086-47694c2adb6a", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/781b09eb-a6d2-42bb-9086-47694c2adb6a/placeHolder", this.lang, ""),
            "control": {"id":"781b09eb-a6d2-42bb-9086-47694c2adb6a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "45872715-5201-4026-976e-e9acc7f28bc1",
            "labelCode": "MomPartList.MomPartList_Qty",
            "code": "Qty",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/45872715-5201-4026-976e-e9acc7f28bc1", this.lang, "数量"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/45872715-5201-4026-976e-e9acc7f28bc1/placeHolder", this.lang, ""),
            "control": {"id":"45872715-5201-4026-976e-e9acc7f28bc1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6af72e3b-6c24-449a-907b-e0e41479351c",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/6af72e3b-6c24-449a-907b-e0e41479351c", this.lang, "材料"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/6af72e3b-6c24-449a-907b-e0e41479351c/placeHolder", this.lang, ""),
            "control": {"id":"6af72e3b-6c24-449a-907b-e0e41479351c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bdd89b50-8572-4285-b489-df8581fbceeb",
            "labelCode": "MomPartList.MomPartList_SingleWeight",
            "code": "SingleWeight",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/bdd89b50-8572-4285-b489-df8581fbceeb", this.lang, "单重"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/bdd89b50-8572-4285-b489-df8581fbceeb/placeHolder", this.lang, ""),
            "control": {"id":"bdd89b50-8572-4285-b489-df8581fbceeb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "43c9b123-0567-4677-94da-af3a0773d6b9",
            "labelCode": "MomPartList.MomPartList_Diameter",
            "code": "Diameter",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/43c9b123-0567-4677-94da-af3a0773d6b9", this.lang, "直径"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/43c9b123-0567-4677-94da-af3a0773d6b9/placeHolder", this.lang, ""),
            "control": {"id":"43c9b123-0567-4677-94da-af3a0773d6b9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9a14b467-8f88-41b6-8955-6705f61f790e",
            "labelCode": "MomPartList.MomPartList_WallThick",
            "code": "WallThick",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/9a14b467-8f88-41b6-8955-6705f61f790e", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/9a14b467-8f88-41b6-8955-6705f61f790e/placeHolder", this.lang, ""),
            "control": {"id":"9a14b467-8f88-41b6-8955-6705f61f790e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "331d9112-f646-49b0-9dd5-367dd5b24537",
            "labelCode": "MomPartList.MomPartList_Len",
            "code": "Len",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/331d9112-f646-49b0-9dd5-367dd5b24537", this.lang, "长度"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/331d9112-f646-49b0-9dd5-367dd5b24537/placeHolder", this.lang, ""),
            "control": {"id":"331d9112-f646-49b0-9dd5-367dd5b24537","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b445c246-0574-41dd-bedf-d798b1b5735a",
            "labelCode": "MomPartList.MomPartList_Width",
            "code": "Width",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b445c246-0574-41dd-bedf-d798b1b5735a", this.lang, "宽度"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b445c246-0574-41dd-bedf-d798b1b5735a/placeHolder", this.lang, ""),
            "control": {"id":"b445c246-0574-41dd-bedf-d798b1b5735a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "142340b4-2206-4f7d-bc2b-f9595fb188db",
            "labelCode": "MomPartList.MomPartList_Height",
            "code": "Height",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/142340b4-2206-4f7d-bc2b-f9595fb188db", this.lang, "高度"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/142340b4-2206-4f7d-bc2b-f9595fb188db/placeHolder", this.lang, ""),
            "control": {"id":"142340b4-2206-4f7d-bc2b-f9595fb188db","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4d56114a-4db9-4275-8091-0172b3ab0aa8",
            "labelCode": "MomPartList.MomPartList_BlankSize",
            "code": "BlankSize",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/4d56114a-4db9-4275-8091-0172b3ab0aa8", this.lang, "下料尺寸"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/4d56114a-4db9-4275-8091-0172b3ab0aa8/placeHolder", this.lang, ""),
            "control": {"id":"4d56114a-4db9-4275-8091-0172b3ab0aa8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9a5187aa-f2f8-453d-922a-2d3d0e0ae1b0",
            "labelCode": "MomPartList.MomPartList_RouteLine",
            "code": "RouteLine",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/9a5187aa-f2f8-453d-922a-2d3d0e0ae1b0", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/9a5187aa-f2f8-453d-922a-2d3d0e0ae1b0/placeHolder", this.lang, ""),
            "control": {"id":"9a5187aa-f2f8-453d-922a-2d3d0e0ae1b0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "451c6bfa-f57e-4afc-866e-b1c245f1ed39",
            "labelCode": "MomPartList.MomPartList_Thick",
            "code": "Thick",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/451c6bfa-f57e-4afc-866e-b1c245f1ed39", this.lang, "厚度"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/451c6bfa-f57e-4afc-866e-b1c245f1ed39/placeHolder", this.lang, ""),
            "control": {"id":"451c6bfa-f57e-4afc-866e-b1c245f1ed39","controltype":"text","require":false,"className":""}
        },
        {
            "id": "528649a4-8b66-4ed7-b947-e51f88a2cbdf",
            "labelCode": "MomCurrentInventory",
            "code": "MomCurrentInventory",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/528649a4-8b66-4ed7-b947-e51f88a2cbdf", this.lang, "当前库存"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/528649a4-8b66-4ed7-b947-e51f88a2cbdf/placeHolder", this.lang, ""),
            "control": {"id":"528649a4-8b66-4ed7-b947-e51f88a2cbdf","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "b63d127d-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"b63d127d-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b63d127d-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"b63d127d-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "b63d127d-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"b63d127d-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b63d127d-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/b63d127d-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"b63d127d-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "f45e80f5-184c-491f-aa0c-bb66cf4680e0",
            "labelCode": "MomBoxNo",
            "code": "MomBoxNo",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f45e80f5-184c-491f-aa0c-bb66cf4680e0", this.lang, "箱号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/f45e80f5-184c-491f-aa0c-bb66cf4680e0/placeHolder", this.lang, ""),
            "control": {"id":"f45e80f5-184c-491f-aa0c-bb66cf4680e0","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "781b09eb-a6d2-42bb-9086-47694c2adb6a",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/781b09eb-a6d2-42bb-9086-47694c2adb6a", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/781b09eb-a6d2-42bb-9086-47694c2adb6a/placeHolder", this.lang, ""),
            "control": {"id":"781b09eb-a6d2-42bb-9086-47694c2adb6a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "39636742-6b17-4ac6-9280-bec1995263dc",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/39636742-6b17-4ac6-9280-bec1995263dc", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/39636742-6b17-4ac6-9280-bec1995263dc/placeHolder", this.lang, ""),
            "control": {"id":"39636742-6b17-4ac6-9280-bec1995263dc","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "6af72e3b-6c24-449a-907b-e0e41479351c",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/6af72e3b-6c24-449a-907b-e0e41479351c", this.lang, "材料"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/6af72e3b-6c24-449a-907b-e0e41479351c/placeHolder", this.lang, ""),
            "control": {"id":"6af72e3b-6c24-449a-907b-e0e41479351c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3b1dcf4a-078e-4a76-a806-e09459f45fde",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/3b1dcf4a-078e-4a76-a806-e09459f45fde", this.lang, "工号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/3b1dcf4a-078e-4a76-a806-e09459f45fde/placeHolder", this.lang, ""),
            "control": {"id":"3b1dcf4a-078e-4a76-a806-e09459f45fde","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e285c885-1fe7-48ee-bd0a-c2fc344d0b15",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/e285c885-1fe7-48ee-bd0a-c2fc344d0b15", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/e285c885-1fe7-48ee-bd0a-c2fc344d0b15/placeHolder", this.lang, ""),
            "control": {"id":"e285c885-1fe7-48ee-bd0a-c2fc344d0b15","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8a713e7-e6c0-4985-bd4a-ed76e5591ac9",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/a8a713e7-e6c0-4985-bd4a-ed76e5591ac9", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("externalcontainer_2751_partslistinventory_QueryScheme/query-scheme-1/a8a713e7-e6c0-4985-bd4a-ed76e5591ac9/placeHolder", this.lang, ""),
            "control": {"id":"a8a713e7-e6c0-4985-bd4a-ed76e5591ac9","controltype":"text","require":false,"className":""}
        }]
                
                
}