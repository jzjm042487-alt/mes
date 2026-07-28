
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
import { DGMOMGLSYMGJGZCRKBRepository } from '../../models/dgmomglsymgjgzcrkbrepository';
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
import { submitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { cancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { DGMOMGLSYMGJGZCRKBProxy } from '../../models/dgmomglsymgjgzcrkbproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMGJGZCRKBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '76f1fa67-dad9-4c49-93b7-2436f9250ce9' },
        DGMOMGLSYMGJGZCRKBProxy,
        DGMOMGLSYMGJGZCRKBRepository,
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
        { provide: FORM_ID, useValue: "6f11ed88-3c04-4250-95cb-18ccfd472c2a" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: submitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: cancelSubmitWithDataId1Handler, multi: true },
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
        },{
        "id": "button-approve",
        "text": this.langService.transform("button-approve", this.lang, "提交审批"),
        "resourceId": "button-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel-approve",
        "text": this.langService.transform("button-cancel-approve", this.lang, "取消提交审批"),
        "resourceId": "button-cancel-approve",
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
        'button-approve': !this.viewModel.stateMachine['canApprove'],
        'button-cancel-approve': !this.viewModel.stateMachine['canCancelApprove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': true,
        'button-delete': true,
        'button-approve': true,
        'button-cancel-approve': true,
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
            case 'button-approve': 
                this.viewModel.submitWithBizDefKey1(args);
                break;
            case 'button-cancel-approve': 
                this.viewModel.cancelSubmitWithDataId1(args);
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
            "id": "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4efb3d65-6178-48ba-9524-787bfb6c4bbf", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4efb3d65-6178-48ba-9524-787bfb6c4bbf/placeHolder", this.lang, ""),
            "control": {"id":"4efb3d65-6178-48ba-9524-787bfb6c4bbf","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9cf5ada2-18ef-495a-8de8-947ed6309ca9", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9cf5ada2-18ef-495a-8de8-947ed6309ca9/placeHolder", this.lang, ""),
            "control": {"id":"9cf5ada2-18ef-495a-8de8-947ed6309ca9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
            "labelCode": "MomApplicant",
            "code": "MomApplicant",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1f2c4c93-bdbf-42e0-8e3d-51ce877bd346", this.lang, "申请人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1f2c4c93-bdbf-42e0-8e3d-51ce877bd346/placeHolder", this.lang, ""),
            "control": {"id":"1f2c4c93-bdbf-42e0-8e3d-51ce877bd346","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ad510733-a6af-4739-a7dd-05cc7adfc32e",
            "labelCode": "MomAssignmentGroup",
            "code": "MomAssignmentGroup",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad510733-a6af-4739-a7dd-05cc7adfc32e", this.lang, "所属作业组"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad510733-a6af-4739-a7dd-05cc7adfc32e/placeHolder", this.lang, ""),
            "control": {"id":"ad510733-a6af-4739-a7dd-05cc7adfc32e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
            "labelCode": "MomDocumentStatus",
            "code": "MomDocumentStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0", this.lang, "单据状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/control/enumValues/0", this.lang, "已完成")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/control/enumValues/1", this.lang, "待出库")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/control/enumValues/2", this.lang, "借出待还回")
                    }]
            }
        },
        {
            "id": "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62/placeHolder", this.lang, ""),
            "control": {"id":"4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDocumentTime","endFieldCode":"MomDocumentTime"}
        },
        {
            "id": "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
            "labelCode": "MomDocumentType",
            "code": "MomDocumentType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54", this.lang, "单据类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/0", this.lang, "入库")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/1", this.lang, "出库")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/2", this.lang, "借用申请")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/3", this.lang, "换新")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/4", this.lang, "申请出库")
                    }]
            }
        },
        {
            "id": "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
            "labelCode": "MomHandledBy",
            "code": "MomHandledBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/da8f8545-e0ab-4fbd-bd27-34e858343d6d", this.lang, "经手人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/da8f8545-e0ab-4fbd-bd27-34e858343d6d/placeHolder", this.lang, ""),
            "control": {"id":"da8f8545-e0ab-4fbd-bd27-34e858343d6d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dbd33155-394d-4f58-b6ad-a306f0e5b429",
            "labelCode": "MomNumber",
            "code": "MomNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dbd33155-394d-4f58-b6ad-a306f0e5b429", this.lang, "单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dbd33155-394d-4f58-b6ad-a306f0e5b429/placeHolder", this.lang, ""),
            "control": {"id":"dbd33155-394d-4f58-b6ad-a306f0e5b429","controltype":"text","require":false,"className":""}
        },
        {
            "id": "006344d5-461b-46f9-8edd-79153a2bb517",
            "labelCode": "MomProcessName",
            "code": "MomProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/006344d5-461b-46f9-8edd-79153a2bb517", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/006344d5-461b-46f9-8edd-79153a2bb517/placeHolder", this.lang, ""),
            "control": {"id":"006344d5-461b-46f9-8edd-79153a2bb517","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
            "labelCode": "MomWareHouseID",
            "code": "MomWareHouseID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b5867b1a-caa3-43dd-8dba-0fd0170b1a14", this.lang, "出入库仓库(仓库信息 的ID)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b5867b1a-caa3-43dd-8dba-0fd0170b1a14/placeHolder", this.lang, ""),
            "control": {"id":"b5867b1a-caa3-43dd-8dba-0fd0170b1a14","controltype":"text","require":false,"className":""}
        },
        {
            "id": "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
            "labelCode": "MomWorkShopId",
            "code": "MomWorkShopId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54830d37-08d1-4ce8-9709-1f7fdc1a97e0", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54830d37-08d1-4ce8-9709-1f7fdc1a97e0/placeHolder", this.lang, ""),
            "control": {"id":"54830d37-08d1-4ce8-9709-1f7fdc1a97e0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
            "labelCode": "MomNotes",
            "code": "MomNotes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f48c12fe-8baa-41b1-bf07-b0bb6d4a0942", this.lang, "备注"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f48c12fe-8baa-41b1-bf07-b0bb6d4a0942/placeHolder", this.lang, ""),
            "control": {"id":"f48c12fe-8baa-41b1-bf07-b0bb6d4a0942","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cece8d38-70a7-4779-ac18-665a2b184ef7",
            "labelCode": "MomIssuedBy",
            "code": "MomIssuedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cece8d38-70a7-4779-ac18-665a2b184ef7", this.lang, "发放人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cece8d38-70a7-4779-ac18-665a2b184ef7/placeHolder", this.lang, ""),
            "control": {"id":"cece8d38-70a7-4779-ac18-665a2b184ef7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "99af2225-9323-4e51-9dd3-c324686b1a66",
            "labelCode": "MomWareHouseName",
            "code": "MomWareHouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/99af2225-9323-4e51-9dd3-c324686b1a66", this.lang, "出入库仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/99af2225-9323-4e51-9dd3-c324686b1a66/placeHolder", this.lang, ""),
            "control": {"id":"99af2225-9323-4e51-9dd3-c324686b1a66","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
            "labelCode": "MomReviewer",
            "code": "MomReviewer",
            "name": this.langService.transform("QueryScheme/query-scheme-1/69fbbf5f-4d93-45fc-aaa0-47d340669fd8", this.lang, "审核人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/69fbbf5f-4d93-45fc-aaa0-47d340669fd8/placeHolder", this.lang, ""),
            "control": {"id":"69fbbf5f-4d93-45fc-aaa0-47d340669fd8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1b1b6357-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"1b1b6357-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "1b1b6357-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"1b1b6357-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1b1b6357-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1b1b6357-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"1b1b6357-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "095d2771-f5ed-4e2d-ba78-97b508e0506e",
            "labelCode": "MomType",
            "code": "MomType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e", this.lang, "类型（0：工具工装 1：劳保）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e/control/enumValues/0", this.lang, "工具工装")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e/control/enumValues/1", this.lang, "劳保")
                    }]
            }
        },
        {
            "id": "f519107a-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "Billing",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "3ae1f902-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3ae1f902-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3ae1f902-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"3ae1f902-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "f519107a-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "Billing",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
            "labelCode": "MomReviewer",
            "code": "MomReviewer",
            "name": this.langService.transform("QueryScheme/query-scheme-1/69fbbf5f-4d93-45fc-aaa0-47d340669fd8", this.lang, "审核人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/69fbbf5f-4d93-45fc-aaa0-47d340669fd8/placeHolder", this.lang, ""),
            "control": {"id":"69fbbf5f-4d93-45fc-aaa0-47d340669fd8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
            "labelCode": "MomApplicant",
            "code": "MomApplicant",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1f2c4c93-bdbf-42e0-8e3d-51ce877bd346", this.lang, "申请人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1f2c4c93-bdbf-42e0-8e3d-51ce877bd346/placeHolder", this.lang, ""),
            "control": {"id":"1f2c4c93-bdbf-42e0-8e3d-51ce877bd346","controltype":"text","require":false,"className":""}
        }]
                
                
}