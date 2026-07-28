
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
import { LJLYVORepository } from '../../models/ljlyvorepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Save1Handler } from '../../viewmodels/handlers/save1handler';
import { Cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { toolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { rootviewmodelmyload1Handler } from '../../viewmodels/handlers/rootviewmodelmyload1handler';
import { rootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { rootMysearch_11Handler } from '../../viewmodels/handlers/rootmysearch_11handler';
import { LJLYSQLISTFrmControllerService as LJLYSQLISTFrmControllerService1 } from '../../services/ljlysqlist_frm_controller';
import { LJLYVOProxy } from '../../models/ljlyvoproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: LJLYVORepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        LJLYSQLISTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'cc584c33-8985-44ef-bff2-522c246a76c5' },
        LJLYVOProxy,
        LJLYVORepository,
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
        { provide: FORM_ID, useValue: "6272f29f-8a05-4909-92b2-c2c0e27886f2" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmyload1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootMysearch_11Handler, multi: true },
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
        this.viewModel.rootviewmodelLoad1(); 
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
        "id": "button-save",
        "text": this.langService.transform("button-save", this.lang, "保存"),
        "resourceId": "button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("button-cancel", this.lang, "取消"),
        "resourceId": "button-cancel",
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
        "id": "toolBarItem-20y7",
        "text": this.langService.transform("toolBarItem-20y7", this.lang, "发放"),
        "resourceId": "toolBarItem-20y7",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-j5r8",
        "text": this.langService.transform("toolBarItem-j5r8", this.lang, "关闭"),
        "resourceId": "toolBarItem-j5r8",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'toolBarItem-20y7': false,
        'toolBarItem-j5r8': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': true,
        'button-save': false,
        'button-cancel': true,
        'button-delete': false,
        'toolBarItem-20y7': true,
        'toolBarItem-j5r8': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.Save1(args);
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
                break;
            case 'toolBarItem-20y7': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'toolBarItem-j5r8': 
                this.viewModel.toolBarItemClick2(args);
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
    querySchemeContainer8hku = {
        position: 'inHead',
        contents: [
        ]
    };
    Sectionqueryschemecontainer8hkuMainTitle = this.langService.transform("Section/query-scheme-container-8hku/mainTitle", this.lang, "");
    Sectionqueryschemecontainer8hkuSubTitle = this.langService.transform("Section/query-scheme-container-8hku/subTitle", this.lang, "");
    filterTextqueryscheme8hku = this.langService.transform("QueryScheme/query-scheme-8hku/filterText", this.lang, "");
    QuerySolutionqueryscheme8hku = this.langService.transform("query-scheme-8hku", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme8hku = [
        {
            "id": "924614c6-06f5-49b8-9f93-2aaa055f74d0",
            "labelCode": "MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/924614c6-06f5-49b8-9f93-2aaa055f74d0", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/924614c6-06f5-49b8-9f93-2aaa055f74d0/placeHolder", this.lang, ""),
            "control": {"id":"924614c6-06f5-49b8-9f93-2aaa055f74d0","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "282ab519-8be5-44ef-935c-1187ea906fe0",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/282ab519-8be5-44ef-935c-1187ea906fe0", this.lang, "部件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/282ab519-8be5-44ef-935c-1187ea906fe0/placeHolder", this.lang, ""),
            "control": {"id":"282ab519-8be5-44ef-935c-1187ea906fe0","controltype":"text","require":false}
        },
        {
            "id": "8db7df9c-0692-4fda-bde5-7ca249b1a294",
            "labelCode": "MomWarehouse",
            "code": "MomWarehouse",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/8db7df9c-0692-4fda-bde5-7ca249b1a294", this.lang, "仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/8db7df9c-0692-4fda-bde5-7ca249b1a294/placeHolder", this.lang, ""),
            "control": {"id":"8db7df9c-0692-4fda-bde5-7ca249b1a294","controltype":"text","require":false}
        },
        {
            "id": "d0cc548b-f54c-4029-848f-c30a66752760",
            "labelCode": "MomComponentDrawingNo",
            "code": "MomComponentDrawingNo",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/d0cc548b-f54c-4029-848f-c30a66752760", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/d0cc548b-f54c-4029-848f-c30a66752760/placeHolder", this.lang, ""),
            "control": {"id":"d0cc548b-f54c-4029-848f-c30a66752760","controltype":"text","require":false}
        },
        {
            "id": "2ce5bb49-169e-4235-8015-7ba4c7c7f42d",
            "labelCode": "MomComponentName",
            "code": "MomComponentName",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/2ce5bb49-169e-4235-8015-7ba4c7c7f42d", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/2ce5bb49-169e-4235-8015-7ba4c7c7f42d/placeHolder", this.lang, ""),
            "control": {"id":"2ce5bb49-169e-4235-8015-7ba4c7c7f42d","controltype":"text","require":false}
        },
        {
            "id": "35973ec2-2716-4bda-96a3-ad9093b09ea2",
            "labelCode": "MomDistributionStatus",
            "code": "MomDistributionStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2", this.lang, "发放状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/0", this.lang, "未发放")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/1", this.lang, "已发放")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/2", this.lang, "关闭")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/3", this.lang, "部分发放")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme8hku = [
        {
            "id": "924614c6-06f5-49b8-9f93-2aaa055f74d0",
            "labelCode": "MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/924614c6-06f5-49b8-9f93-2aaa055f74d0", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/924614c6-06f5-49b8-9f93-2aaa055f74d0/placeHolder", this.lang, ""),
            "control": {"id":"924614c6-06f5-49b8-9f93-2aaa055f74d0","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "282ab519-8be5-44ef-935c-1187ea906fe0",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/282ab519-8be5-44ef-935c-1187ea906fe0", this.lang, "部件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/282ab519-8be5-44ef-935c-1187ea906fe0/placeHolder", this.lang, ""),
            "control": {"id":"282ab519-8be5-44ef-935c-1187ea906fe0","controltype":"text","require":false}
        },
        {
            "id": "8db7df9c-0692-4fda-bde5-7ca249b1a294",
            "labelCode": "MomWarehouse",
            "code": "MomWarehouse",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/8db7df9c-0692-4fda-bde5-7ca249b1a294", this.lang, "仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/8db7df9c-0692-4fda-bde5-7ca249b1a294/placeHolder", this.lang, ""),
            "control": {"id":"8db7df9c-0692-4fda-bde5-7ca249b1a294","controltype":"text","require":false}
        },
        {
            "id": "d0cc548b-f54c-4029-848f-c30a66752760",
            "labelCode": "MomComponentDrawingNo",
            "code": "MomComponentDrawingNo",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/d0cc548b-f54c-4029-848f-c30a66752760", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/d0cc548b-f54c-4029-848f-c30a66752760/placeHolder", this.lang, ""),
            "control": {"id":"d0cc548b-f54c-4029-848f-c30a66752760","controltype":"text","require":false}
        },
        {
            "id": "2ce5bb49-169e-4235-8015-7ba4c7c7f42d",
            "labelCode": "MomComponentName",
            "code": "MomComponentName",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/2ce5bb49-169e-4235-8015-7ba4c7c7f42d", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/2ce5bb49-169e-4235-8015-7ba4c7c7f42d/placeHolder", this.lang, ""),
            "control": {"id":"2ce5bb49-169e-4235-8015-7ba4c7c7f42d","controltype":"text","require":false}
        },
        {
            "id": "35973ec2-2716-4bda-96a3-ad9093b09ea2",
            "labelCode": "MomDistributionStatus",
            "code": "MomDistributionStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2", this.lang, "发放状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/0", this.lang, "未发放")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/1", this.lang, "已发放")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/2", this.lang, "关闭")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/3", this.lang, "部分发放")
                    }]
            }
        }]
                
                
}