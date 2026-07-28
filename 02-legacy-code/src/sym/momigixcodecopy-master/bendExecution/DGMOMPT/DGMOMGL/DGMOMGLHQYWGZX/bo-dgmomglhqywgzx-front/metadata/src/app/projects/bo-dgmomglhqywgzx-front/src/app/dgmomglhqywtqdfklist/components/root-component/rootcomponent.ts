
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
import { DGMOMGLSYMWTQDFKRepository } from '../../models/dgmomglsymwtqdfkrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { LoadList1Handler } from '../../viewmodels/handlers/loadlist1handler';
import { OpenSidebarAndAdd1Handler } from '../../viewmodels/handlers/opensidebarandadd1handler';
import { OpenSidebarAndEdit1Handler } from '../../viewmodels/handlers/opensidebarandedit1handler';
import { OpenSidebarAndView1Handler } from '../../viewmodels/handlers/opensidebarandview1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Save1Handler } from '../../viewmodels/handlers/save1handler';
import { Cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { AddItem1Handler } from '../../viewmodels/handlers/additem1handler';
import { RemoveItem1Handler } from '../../viewmodels/handlers/removeitem1handler';
import { CheckBeforeClosingSidebar1Handler } from '../../viewmodels/handlers/checkbeforeclosingsidebar1handler';
import { CloseSidebar1Handler } from '../../viewmodels/handlers/closesidebar1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { toolBarItemClick3Handler } from '../../viewmodels/handlers/toolbaritemclick3handler';
import { DGMOMGLHQYWTQDFKListFrmControllerService as DGMOMGLHQYWTQDFKListFrmControllerService1 } from '../../services/dgmomglhqywtqdfklist_frm_controller';
import { DGMOMGLSYMWTQDFKProxy } from '../../models/dgmomglsymwtqdfkproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMWTQDFKRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQYWTQDFKListFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '9ad8c498-ee88-4e77-8cad-c47f03bc5e7e' },
        DGMOMGLSYMWTQDFKProxy,
        DGMOMGLSYMWTQDFKRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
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
        { provide: FORM_ID, useValue: "f9925fde-b85a-4d69-b8f0-9c125c1b682c" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenSidebarAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenSidebarAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenSidebarAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: AddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: CheckBeforeClosingSidebar1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: CloseSidebar1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick3Handler, multi: true },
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
        this.detailFormToolbarToolbarItems.forEach((toolbarItem) => {
            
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
        this.viewModel.LoadList1(); 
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
        "id": "toolBarItem-e337",
        "text": this.langService.transform("toolBarItem-e337", this.lang, "同步"),
        "resourceId": "toolBarItem-e337",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-3o1y",
        "text": this.langService.transform("toolBarItem-3o1y", this.lang, "撤回"),
        "resourceId": "toolBarItem-3o1y",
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
        'toolBarItem-e337': false,
        'toolBarItem-3o1y': false,
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'toolBarItem-e337': true,
        'toolBarItem-3o1y': true,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.OpenSidebarAndAdd1(args);
                break;
            case 'button-edit': 
                this.viewModel.OpenSidebarAndEdit1(args);
                break;
            case 'toolBarItem-e337': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'toolBarItem-3o1y': 
                this.viewModel.toolBarItemClick3(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
        }
    }
    detailFormToolbarToolbarItems = [{
        "id": "button-sidebar-add",
        "text": this.langService.transform("button-sidebar-add", this.lang, "新增"),
        "resourceId": "button-sidebar-add",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-sidebar-edit",
        "text": this.langService.transform("button-sidebar-edit", this.lang, "编辑"),
        "resourceId": "button-sidebar-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    detailFormToolbarToolbarItemsStates = {
        'button-sidebar-add': !this.viewModel.stateMachine['canAdd'],
        'button-sidebar-edit': !this.viewModel.stateMachine['canEdit'],
    };
    detailFormToolbarToolbarItemsVisibleStates = {
        'button-sidebar-add': true,
        'button-sidebar-edit': true,
    };

    detailFormToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-sidebar-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-sidebar-edit': 
                this.viewModel.Edit1(args);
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
    querySchemeContainerGiip = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemecontainergiipMainTitle = this.langService.transform("Section/query-scheme-container-giip/mainTitle", this.lang, "");
    SectionqueryschemecontainergiipSubTitle = this.langService.transform("Section/query-scheme-container-giip/subTitle", this.lang, "");
    filterTextqueryschemegiip = this.langService.transform("QueryScheme/query-scheme-giip/filterText", this.lang, "");
    QuerySolutionqueryschemegiip = this.langService.transform("query-scheme-giip", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemegiip = [
        {
            "id": "7a9969ff-0643-4c48-b547-123a3dbc18d8",
            "labelCode": "MomProblemNumber",
            "code": "MomProblemNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/7a9969ff-0643-4c48-b547-123a3dbc18d8", this.lang, "问题清单号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/7a9969ff-0643-4c48-b547-123a3dbc18d8/placeHolder", this.lang, ""),
            "control": {"id":"7a9969ff-0643-4c48-b547-123a3dbc18d8","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "ca0d805d-f65e-4964-88c4-c97c91083434",
            "labelCode": "MomPartNumber",
            "code": "MomPartNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/ca0d805d-f65e-4964-88c4-c97c91083434", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/ca0d805d-f65e-4964-88c4-c97c91083434/placeHolder", this.lang, ""),
            "control": {"id":"ca0d805d-f65e-4964-88c4-c97c91083434","controltype":"text","require":false}
        },
        {
            "id": "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
            "labelCode": "ProposeWorkshop",
            "code": "ProposeWorkshop",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c", this.lang, "提出车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c/placeHolder", this.lang, ""),
            "control": {"id":"f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c","controltype":"text","require":false}
        },
        {
            "id": "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
            "labelCode": "Proposer",
            "code": "Proposer",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/4558557d-2ae4-483f-a2ae-754ee4d6bf5c", this.lang, "提出人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/4558557d-2ae4-483f-a2ae-754ee4d6bf5c/placeHolder", this.lang, ""),
            "control": {"id":"4558557d-2ae4-483f-a2ae-754ee4d6bf5c","controltype":"text","require":false}
        },
        {
            "id": "5efa5cc6-484d-4c94-9786-281f27b20742",
            "labelCode": "ProposeTime",
            "code": "ProposeTime",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/5efa5cc6-484d-4c94-9786-281f27b20742", this.lang, "提出时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/5efa5cc6-484d-4c94-9786-281f27b20742/placeHolder", this.lang, ""),
            "control": {"id":"5efa5cc6-484d-4c94-9786-281f27b20742","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"ProposeTime","endFieldCode":"ProposeTime"}
        },
        {
            "id": "1a7ff187-75d7-4be7-9cb6-e007d609f258",
            "labelCode": "ProcessingStatus",
            "code": "ProcessingStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258", this.lang, "处理状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/1", this.lang, "处理未解决")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/2", this.lang, "处理已解决")
                    }]
            }
        }]
    presetFieldConfigsqueryschemegiip = [
        {
            "id": "7a9969ff-0643-4c48-b547-123a3dbc18d8",
            "labelCode": "MomProblemNumber",
            "code": "MomProblemNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/7a9969ff-0643-4c48-b547-123a3dbc18d8", this.lang, "问题清单号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/7a9969ff-0643-4c48-b547-123a3dbc18d8/placeHolder", this.lang, ""),
            "control": {"id":"7a9969ff-0643-4c48-b547-123a3dbc18d8","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "ca0d805d-f65e-4964-88c4-c97c91083434",
            "labelCode": "MomPartNumber",
            "code": "MomPartNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/ca0d805d-f65e-4964-88c4-c97c91083434", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/ca0d805d-f65e-4964-88c4-c97c91083434/placeHolder", this.lang, ""),
            "control": {"id":"ca0d805d-f65e-4964-88c4-c97c91083434","controltype":"text","require":false}
        },
        {
            "id": "f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c",
            "labelCode": "ProposeWorkshop",
            "code": "ProposeWorkshop",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c", this.lang, "提出车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c/placeHolder", this.lang, ""),
            "control": {"id":"f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c","controltype":"text","require":false}
        },
        {
            "id": "4558557d-2ae4-483f-a2ae-754ee4d6bf5c",
            "labelCode": "Proposer",
            "code": "Proposer",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/4558557d-2ae4-483f-a2ae-754ee4d6bf5c", this.lang, "提出人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/4558557d-2ae4-483f-a2ae-754ee4d6bf5c/placeHolder", this.lang, ""),
            "control": {"id":"4558557d-2ae4-483f-a2ae-754ee4d6bf5c","controltype":"text","require":false}
        },
        {
            "id": "5efa5cc6-484d-4c94-9786-281f27b20742",
            "labelCode": "ProposeTime",
            "code": "ProposeTime",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/5efa5cc6-484d-4c94-9786-281f27b20742", this.lang, "提出时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/5efa5cc6-484d-4c94-9786-281f27b20742/placeHolder", this.lang, ""),
            "control": {"id":"5efa5cc6-484d-4c94-9786-281f27b20742","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"ProposeTime","endFieldCode":"ProposeTime"}
        },
        {
            "id": "1a7ff187-75d7-4be7-9cb6-e007d609f258",
            "labelCode": "ProcessingStatus",
            "code": "ProcessingStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258", this.lang, "处理状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/1", this.lang, "处理未解决")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/2", this.lang, "处理已解决")
                    }]
            }
        }]
                
                
SideBar_detailformsidebar = this.langService.transform("detail-form-sidebar", this.lang, "");
}