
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
import { DGMOMGLHQYHBJLKRepository } from '../../models/dgmomglhqyhbjlkrepository';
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
import { DGMOMGLHQYHBJLKProxy } from '../../models/dgmomglhqyhbjlkproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJLKRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'cca4c0dd-4139-49ab-859e-2004ca939e96' },
        DGMOMGLHQYHBJLKProxy,
        DGMOMGLHQYHBJLKRepository,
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
        { provide: FORM_ID, useValue: "e2b80a4c-0047-467b-8986-9019f26809ec" },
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
        'button-view': true,
        'button-delete': true,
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
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1/placeHolder", this.lang, ""),
            "control": {"id":"dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "66949638-c605-4f6c-b3e4-5ac3d699b864",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/66949638-c605-4f6c-b3e4-5ac3d699b864", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/66949638-c605-4f6c-b3e4-5ac3d699b864/placeHolder", this.lang, ""),
            "control": {"id":"66949638-c605-4f6c-b3e4-5ac3d699b864","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
            "labelCode": "MomHJGLId.MomHJGLId",
            "code": "MomHJGLId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f", this.lang, "烘机管理id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f/placeHolder", this.lang, ""),
            "control": {"id":"1a02c1b9-0ab2-4ad8-8be3-50186469859f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
            "labelCode": "MomHJGLId.MomHJGLId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eb4788b8-b3bf-4175-b8ce-bad316e610a0", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eb4788b8-b3bf-4175-b8ce-bad316e610a0/placeHolder", this.lang, ""),
            "control": {"id":"eb4788b8-b3bf-4175-b8ce-bad316e610a0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
            "code": "MomDryingMachineNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3ef0ba06-8600-4b8c-a711-7ddf2372aff9", this.lang, "烘机编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3ef0ba06-8600-4b8c-a711-7ddf2372aff9/placeHolder", this.lang, ""),
            "control": {"id":"3ef0ba06-8600-4b8c-a711-7ddf2372aff9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2541255c-2045-4d2b-a3ad-86002d58d233",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineName",
            "code": "MomDryingMachineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2541255c-2045-4d2b-a3ad-86002d58d233", this.lang, "烘机名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2541255c-2045-4d2b-a3ad-86002d58d233/placeHolder", this.lang, ""),
            "control": {"id":"2541255c-2045-4d2b-a3ad-86002d58d233","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineType",
            "code": "MomDryingMachineType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f", this.lang, "烘机类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/control/enumValues/0", this.lang, "常规")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/control/enumValues/1", this.lang, "核电")
                    }]
            }
        },
        {
            "id": "794967ec-b0df-4fab-bd7e-30c0987e1d06",
            "labelCode": "MomInventoryId.MomInventoryId",
            "code": "MomInventoryId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06", this.lang, "库存明细id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06/placeHolder", this.lang, ""),
            "control": {"id":"794967ec-b0df-4fab-bd7e-30c0987e1d06","controltype":"text","require":false,"className":""}
        },
        {
            "id": "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
            "labelCode": "MomInventoryId.MomInventoryId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/22f10d7e-7e3f-4e60-9720-59bd12fd7cdf", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/22f10d7e-7e3f-4e60-9720-59bd12fd7cdf/placeHolder", this.lang, ""),
            "control": {"id":"22f10d7e-7e3f-4e60-9720-59bd12fd7cdf","controltype":"text","require":false,"className":""}
        },
        {
            "id": "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
            "labelCode": "MomInventoryId.MomInventoryId_MomPhysicallnventory",
            "code": "MomPhysicallnventory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/98d18c53-03ad-4fc4-b4f4-489a77ad6caf", this.lang, "实物库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/98d18c53-03ad-4fc4-b4f4-489a77ad6caf/placeHolder", this.lang, ""),
            "control": {"id":"98d18c53-03ad-4fc4-b4f4-489a77ad6caf","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
            "labelCode": "MomInventoryId.MomInventoryId_MomMaterialId",
            "code": "MomMaterialId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/44c39542-0d0b-4acb-a0c2-d4bf59d8a639", this.lang, "物料信息id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/44c39542-0d0b-4acb-a0c2-d4bf59d8a639/placeHolder", this.lang, ""),
            "control": {"id":"44c39542-0d0b-4acb-a0c2-d4bf59d8a639","controltype":"text","require":false,"className":""}
        },
        {
            "id": "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
            "labelCode": "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
            "code": "MomGoodsAllocationId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/94bc3cf6-b6f9-45da-b207-1418965ba4f8", this.lang, "货位id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/94bc3cf6-b6f9-45da-b207-1418965ba4f8/placeHolder", this.lang, ""),
            "control": {"id":"94bc3cf6-b6f9-45da-b207-1418965ba4f8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "329bbddf-03cc-4128-94a5-e9dcca29857f",
            "labelCode": "MomInventoryId.MomInventoryId_MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/329bbddf-03cc-4128-94a5-e9dcca29857f", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/329bbddf-03cc-4128-94a5-e9dcca29857f/placeHolder", this.lang, ""),
            "control": {"id":"329bbddf-03cc-4128-94a5-e9dcca29857f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b994176d-d077-436d-a0e6-6c3d614fe70a",
            "labelCode": "MomInventoryId.MomInventoryId_MomPeriodValidity",
            "code": "MomPeriodValidity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b994176d-d077-436d-a0e6-6c3d614fe70a", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b994176d-d077-436d-a0e6-6c3d614fe70a/placeHolder", this.lang, ""),
            "control": {"id":"b994176d-d077-436d-a0e6-6c3d614fe70a","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomPeriodValidity","endFieldCode":"MomPeriodValidity"}
        },
        {
            "id": "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ccbf7673-55b5-424a-9c93-4f7d77f1d9ad", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ccbf7673-55b5-424a-9c93-4f7d77f1d9ad/placeHolder", this.lang, ""),
            "control": {"id":"ccbf7673-55b5-424a-9c93-4f7d77f1d9ad","controltype":"text","require":false,"className":""}
        },
        {
            "id": "148686ce-a71a-429a-a6f4-75c590cdc841",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
            "code": "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/148686ce-a71a-429a-a6f4-75c590cdc841", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/148686ce-a71a-429a-a6f4-75c590cdc841/placeHolder", this.lang, ""),
            "control": {"id":"148686ce-a71a-429a-a6f4-75c590cdc841","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fa2ae8b1-58e1-4e59-9eda-9b6414c04de9", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fa2ae8b1-58e1-4e59-9eda-9b6414c04de9/placeHolder", this.lang, ""),
            "control": {"id":"fa2ae8b1-58e1-4e59-9eda-9b6414c04de9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
            "code": "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/60ed8635-f1bf-4e93-9bc9-0597b88023f4", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/60ed8635-f1bf-4e93-9bc9-0597b88023f4/placeHolder", this.lang, ""),
            "control": {"id":"60ed8635-f1bf-4e93-9bc9-0597b88023f4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4a5f1b93-6772-4306-ac7e-383152643e1e",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
            "code": "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4a5f1b93-6772-4306-ac7e-383152643e1e", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4a5f1b93-6772-4306-ac7e-383152643e1e/placeHolder", this.lang, ""),
            "control": {"id":"4a5f1b93-6772-4306-ac7e-383152643e1e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
            "labelCode": "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation(MomGoodsAllocationId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a951d5ff-6079-4e57-9504-17ee2fd32fd7", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a951d5ff-6079-4e57-9504-17ee2fd32fd7/placeHolder", this.lang, ""),
            "control": {"id":"a951d5ff-6079-4e57-9504-17ee2fd32fd7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "18e44939-d69e-4449-a5d1-9e7d057e8893",
            "labelCode": "MomInventoryId.MomInventoryId_MomStartBakingTime",
            "code": "MomStartBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/18e44939-d69e-4449-a5d1-9e7d057e8893", this.lang, "开始烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/18e44939-d69e-4449-a5d1-9e7d057e8893/placeHolder", this.lang, ""),
            "control": {"id":"18e44939-d69e-4449-a5d1-9e7d057e8893","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomStartBakingTime","endFieldCode":"MomStartBakingTime"}
        },
        {
            "id": "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
            "labelCode": "MomInventoryId.MomInventoryId_MomEndBakingTime",
            "code": "MomEndBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3bb82c5f-e9aa-4af2-9a25-3e092064f8a9", this.lang, "完成烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3bb82c5f-e9aa-4af2-9a25-3e092064f8a9/placeHolder", this.lang, ""),
            "control": {"id":"3bb82c5f-e9aa-4af2-9a25-3e092064f8a9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomEndBakingTime","endFieldCode":"MomEndBakingTime"}
        },
        {
            "id": "02389d4e-4915-4460-89e2-92b2c44064fc",
            "labelCode": "MomInventoryId.MomInventoryId_MomActualMinTemp",
            "code": "MomActualMinTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02389d4e-4915-4460-89e2-92b2c44064fc", this.lang, "实际最低温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02389d4e-4915-4460-89e2-92b2c44064fc/placeHolder", this.lang, ""),
            "control": {"id":"02389d4e-4915-4460-89e2-92b2c44064fc","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
            "labelCode": "MomInventoryId.MomInventoryId_MomActualMaxTemp",
            "code": "MomActualMaxTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0bd4ba71-9403-4225-8e63-38f4b8b3ba3d", this.lang, "实际最高温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0bd4ba71-9403-4225-8e63-38f4b8b3ba3d/placeHolder", this.lang, ""),
            "control": {"id":"0bd4ba71-9403-4225-8e63-38f4b8b3ba3d","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "5be90a23-8796-461c-a0e6-95598f1d8229",
            "labelCode": "MomInventoryId.MomInventoryId_MomReachTempTime",
            "code": "MomReachTempTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5be90a23-8796-461c-a0e6-95598f1d8229", this.lang, "达到温度时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5be90a23-8796-461c-a0e6-95598f1d8229/placeHolder", this.lang, ""),
            "control": {"id":"5be90a23-8796-461c-a0e6-95598f1d8229","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomReachTempTime","endFieldCode":"MomReachTempTime"}
        },
        {
            "id": "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
            "labelCode": "MomEmployeeId.MomEmployeeId",
            "code": "MomEmployeeId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38", this.lang, "操作人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38/placeHolder", this.lang, ""),
            "control": {"id":"6f2af5fd-76a0-4c14-b4aa-9dffedec5b38","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1e847470-5d44-45f2-ae11-6b182a7ac77b",
            "labelCode": "MomEmployeeId.MomEmployeeId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1e847470-5d44-45f2-ae11-6b182a7ac77b", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1e847470-5d44-45f2-ae11-6b182a7ac77b/placeHolder", this.lang, ""),
            "control": {"id":"1e847470-5d44-45f2-ae11-6b182a7ac77b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
            "labelCode": "MomEmployeeId.MomEmployeeId_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9ee3d91d-0a00-417b-8c5d-417e541d4df8", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9ee3d91d-0a00-417b-8c5d-417e541d4df8/placeHolder", this.lang, ""),
            "control": {"id":"9ee3d91d-0a00-417b-8c5d-417e541d4df8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
            "labelCode": "MomEmployeeId.MomEmployeeId_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5b829ce0-5a03-401c-af68-2d7e88e5ffae", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5b829ce0-5a03-401c-af68-2d7e88e5ffae/placeHolder", this.lang, ""),
            "control": {"id":"5b829ce0-5a03-401c-af68-2d7e88e5ffae","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9b7d73e4-9e82-4c96-928e-354ee82b518e",
            "labelCode": "MomCreateEdit",
            "code": "MomCreateEdit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9b7d73e4-9e82-4c96-928e-354ee82b518e", this.lang, "数据新增和更新的人和时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9b7d73e4-9e82-4c96-928e-354ee82b518e/placeHolder", this.lang, ""),
            "control": {"id":"9b7d73e4-9e82-4c96-928e-354ee82b518e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "05b9b511-267b-4b06-a1cf-5a95b151f521",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/05b9b511-267b-4b06-a1cf-5a95b151f521/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId",
            "code": "MomMigrationTaskId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b44afb3-4f0d-4c95-aee6-bf2f913a8348", this.lang, "移库任务主表Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b44afb3-4f0d-4c95-aee6-bf2f913a8348/placeHolder", this.lang, ""),
            "control": {"id":"6b44afb3-4f0d-4c95-aee6-bf2f913a8348","controltype":"text","require":false,"className":""}
        },
        {
            "id": "acfe5874-6d43-4456-a4ba-0940fcff4f78",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/acfe5874-6d43-4456-a4ba-0940fcff4f78", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/acfe5874-6d43-4456-a4ba-0940fcff4f78/placeHolder", this.lang, ""),
            "control": {"id":"acfe5874-6d43-4456-a4ba-0940fcff4f78","controltype":"text","require":false,"className":""}
        },
        {
            "id": "16c90bce-0fb9-4a68-a82c-47765317e286",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus",
            "code": "MomExecutionStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286", this.lang, "执行状态 (0: 未开始 1：执行中 2：已完成）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/control/enumValues/0", this.lang, "未开始")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/control/enumValues/1", this.lang, "执行中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/16c90bce-0fb9-4a68-a82c-47765317e286/control/enumValues/2", this.lang, "已完成")
                    }]
            }
        },
        {
            "id": "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomTansferTime",
            "code": "MomTansferTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e91e6d10-4d3f-402c-bbaa-fd619d2397dc", this.lang, "移库时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e91e6d10-4d3f-402c-bbaa-fd619d2397dc/placeHolder", this.lang, ""),
            "control": {"id":"e91e6d10-4d3f-402c-bbaa-fd619d2397dc","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomTansferTime","endFieldCode":"MomTansferTime"}
        },
        {
            "id": "7a8b77d3-0204-44d1-9b11-95995559bbd3",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomTaskTime",
            "code": "MomTaskTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7a8b77d3-0204-44d1-9b11-95995559bbd3", this.lang, "任务时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7a8b77d3-0204-44d1-9b11-95995559bbd3/placeHolder", this.lang, ""),
            "control": {"id":"7a8b77d3-0204-44d1-9b11-95995559bbd3","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomTaskTime","endFieldCode":"MomTaskTime"}
        },
        {
            "id": "6515b128-2285-4fbc-9d58-6d8ad4663fff",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld",
            "code": "MomEmployeeld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6515b128-2285-4fbc-9d58-6d8ad4663fff", this.lang, "申请人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6515b128-2285-4fbc-9d58-6d8ad4663fff/placeHolder", this.lang, ""),
            "control": {"id":"6515b128-2285-4fbc-9d58-6d8ad4663fff","controltype":"text","require":false,"className":""}
        },
        {
            "id": "72163443-67c6-45ed-b3d6-493b7ac1f238",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod",
            "code": "MomGenerationMethod",
            "name": this.langService.transform("QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238", this.lang, "生成方式 (0: 手动生成 1：自动生成）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238/control/enumValues/0", this.lang, "手动生成")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/72163443-67c6-45ed-b3d6-493b7ac1f238/control/enumValues/1", this.lang, "自动生成")
                    }]
            }
        },
        {
            "id": "bcc0ecb1-3955-4b52-bd91-dcf962840307",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber",
            "code": "MomTaskNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bcc0ecb1-3955-4b52-bd91-dcf962840307", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bcc0ecb1-3955-4b52-bd91-dcf962840307/placeHolder", this.lang, ""),
            "control": {"id":"bcc0ecb1-3955-4b52-bd91-dcf962840307","controltype":"text","require":false,"className":""}
        },
        {
            "id": "075d9be0-3608-4b77-9901-45cc65ba5db5",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/075d9be0-3608-4b77-9901-45cc65ba5db5", this.lang, "作业仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/075d9be0-3608-4b77-9901-45cc65ba5db5/placeHolder", this.lang, ""),
            "control": {"id":"075d9be0-3608-4b77-9901-45cc65ba5db5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "54a57387-fa0b-4d32-b68e-25190ef80122",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomBakingTime",
            "code": "MomBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54a57387-fa0b-4d32-b68e-25190ef80122", this.lang, "烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54a57387-fa0b-4d32-b68e-25190ef80122/placeHolder", this.lang, ""),
            "control": {"id":"54a57387-fa0b-4d32-b68e-25190ef80122","controltype":"text","require":false,"className":""}
        },
        {
            "id": "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature",
            "code": "MomBakingTemperature",
            "name": this.langService.transform("QueryScheme/query-scheme-1/46dcfe96-8886-4b20-b7f1-cb80ae648bbc", this.lang, "烘焙温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/46dcfe96-8886-4b20-b7f1-cb80ae648bbc/placeHolder", this.lang, ""),
            "control": {"id":"46dcfe96-8886-4b20-b7f1-cb80ae648bbc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cf9a3475-73ff-445f-81c1-e711a04507ba",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume",
            "code": "MomSumBakingVolume",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cf9a3475-73ff-445f-81c1-e711a04507ba", this.lang, "总烘焙量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cf9a3475-73ff-445f-81c1-e711a04507ba/placeHolder", this.lang, ""),
            "control": {"id":"cf9a3475-73ff-445f-81c1-e711a04507ba","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume",
            "code": "MomWaitBakingVolume",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8051bc83-b343-4461-ab9d-f01f8af8c5b3", this.lang, "待烘焙量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8051bc83-b343-4461-ab9d-f01f8af8c5b3/placeHolder", this.lang, ""),
            "control": {"id":"8051bc83-b343-4461-ab9d-f01f8af8c5b3","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
            "labelCode": "MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails",
            "code": "MomBakingDetails",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8f8d5859-64ce-49c5-952e-db3e75cd4f27", this.lang, "烘焙明细"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8f8d5859-64ce-49c5-952e-db3e75cd4f27/placeHolder", this.lang, ""),
            "control": {"id":"8f8d5859-64ce-49c5-952e-db3e75cd4f27","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
            "labelCode": "MomBakingStatus",
            "code": "MomBakingStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d", this.lang, "烘焙状态（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/0", this.lang, "待烘焙")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/1", this.lang, "烘焙中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/2", this.lang, "停炉中")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/3", this.lang, "保温中")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a66717e1-e51e-49ee-8df7-17907d4b4a0d/control/enumValues/4", this.lang, "已结束")
                    }]
            }
        },
        {
            "id": "f665732b-f667-4b5f-b8c0-b61cfef1852d",
            "labelCode": "MomBakingStartTime",
            "code": "MomBakingStartTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f665732b-f667-4b5f-b8c0-b61cfef1852d", this.lang, "烘焙开始时间（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f665732b-f667-4b5f-b8c0-b61cfef1852d/placeHolder", this.lang, ""),
            "control": {"id":"f665732b-f667-4b5f-b8c0-b61cfef1852d","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomBakingStartTime","endFieldCode":"MomBakingStartTime"}
        },
        {
            "id": "a17aa565-471b-44ee-9459-f2ba11e9b176",
            "labelCode": "MomBakingEndTime",
            "code": "MomBakingEndTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a17aa565-471b-44ee-9459-f2ba11e9b176", this.lang, "烘焙结束时间（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a17aa565-471b-44ee-9459-f2ba11e9b176/placeHolder", this.lang, ""),
            "control": {"id":"a17aa565-471b-44ee-9459-f2ba11e9b176","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomBakingEndTime","endFieldCode":"MomBakingEndTime"}
        },
        {
            "id": "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
            "labelCode": "MomBWStartTime",
            "code": "MomBWStartTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd", this.lang, "保温开始时间（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd/placeHolder", this.lang, ""),
            "control": {"id":"5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomBWStartTime","endFieldCode":"MomBWStartTime"}
        },
        {
            "id": "7977ac46-df02-480d-92f1-2d7f0421b996",
            "labelCode": "MomMaxBWTime",
            "code": "MomMaxBWTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7977ac46-df02-480d-92f1-2d7f0421b996", this.lang, "最大保温时间（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7977ac46-df02-480d-92f1-2d7f0421b996/placeHolder", this.lang, ""),
            "control": {"id":"7977ac46-df02-480d-92f1-2d7f0421b996","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomMaxBWTime","endFieldCode":"MomMaxBWTime"}
        },
        {
            "id": "09009124-fbca-4130-b904-fff55fe49476",
            "labelCode": "MomMaxFurnacesNum",
            "code": "MomMaxFurnacesNum",
            "name": this.langService.transform("QueryScheme/query-scheme-1/09009124-fbca-4130-b904-fff55fe49476", this.lang, "最大装炉量（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/09009124-fbca-4130-b904-fff55fe49476/placeHolder", this.lang, ""),
            "control": {"id":"09009124-fbca-4130-b904-fff55fe49476","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
            "labelCode": "MomActualFurnacesNum",
            "code": "MomActualFurnacesNum",
            "name": this.langService.transform("QueryScheme/query-scheme-1/39c43cd9-d9fc-4f00-9282-4b6a28a9868e", this.lang, "实际装炉量（郭老板，烘焙执行app用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/39c43cd9-d9fc-4f00-9282-4b6a28a9868e/placeHolder", this.lang, ""),
            "control": {"id":"39c43cd9-d9fc-4f00-9282-4b6a28a9868e","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
            "labelCode": "MomType",
            "code": "MomType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7", this.lang, "数据区分（列表过滤用-----正常烘焙）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7/placeHolder", this.lang, ""),
            "control": {"id":"ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "2541255c-2045-4d2b-a3ad-86002d58d233",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineName",
            "code": "MomDryingMachineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2541255c-2045-4d2b-a3ad-86002d58d233", this.lang, "烘机名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2541255c-2045-4d2b-a3ad-86002d58d233/placeHolder", this.lang, ""),
            "control": {"id":"2541255c-2045-4d2b-a3ad-86002d58d233","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineType",
            "code": "MomDryingMachineType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f", this.lang, "烘机类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/control/enumValues/0", this.lang, "常规")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b81adc8b-bb4c-4d27-a46d-41231c80ad7f/control/enumValues/1", this.lang, "核电")
                    }]
            }
        },
        {
            "id": "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
            "code": "MomDryingMachineNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3ef0ba06-8600-4b8c-a711-7ddf2372aff9", this.lang, "烘机编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3ef0ba06-8600-4b8c-a711-7ddf2372aff9/placeHolder", this.lang, ""),
            "control": {"id":"3ef0ba06-8600-4b8c-a711-7ddf2372aff9","controltype":"text","require":false,"className":""}
        }]
                
                
}