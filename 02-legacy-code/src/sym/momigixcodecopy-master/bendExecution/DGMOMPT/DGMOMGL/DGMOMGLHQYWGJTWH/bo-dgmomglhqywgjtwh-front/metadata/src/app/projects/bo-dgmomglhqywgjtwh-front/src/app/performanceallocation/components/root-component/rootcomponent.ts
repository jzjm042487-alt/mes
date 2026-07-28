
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

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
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
import { DGMOMGLHQYJXPZRepository } from '../../models/dgmomglhqyjxpzrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { PerformanceAllocationFrmControllerService as PerformanceAllocationFrmControllerService1 } from '../../services/performanceallocation_frm_controller';
import { DGMOMGLHQYJXPZProxy } from '../../models/dgmomglhqyjxpzproxy';
import { Modalcontainer2586performanceallocationwhRootComponent } from '../../externalcomponents/modalcontainer_2586/performanceallocationwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_2586' : Modalcontainer2586performanceallocationwhRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYJXPZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        PerformanceAllocationFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMGLHQYJXPZProxy,
        DGMOMGLHQYJXPZRepository,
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
        { provide: FORM_ID, useValue: "4d514e68-c307-4390-b9a6-e508f00c427b" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod2Handler, multi: true },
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
            'button-add': true,
            'button-edit': true,
            'button-view': true,
            'button-delete': true,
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
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-view': 
                this.viewModel.rootviewmodelmymethod2(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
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
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "筛选");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "d1dec88f-8880-4aef-b0d4-be2f67dc95e6",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d1dec88f-8880-4aef-b0d4-be2f67dc95e6", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d1dec88f-8880-4aef-b0d4-be2f67dc95e6/placeHolder", this.lang, ""),
            "control": {"id":"d1dec88f-8880-4aef-b0d4-be2f67dc95e6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "80ed5213-4b68-4eca-8b37-2e206798a5cc",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/80ed5213-4b68-4eca-8b37-2e206798a5cc", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/80ed5213-4b68-4eca-8b37-2e206798a5cc/placeHolder", this.lang, ""),
            "control": {"id":"80ed5213-4b68-4eca-8b37-2e206798a5cc","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
            "labelCode": "ExternalDiameter",
            "code": "ExternalDiameter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fa5a8fb4-b44c-4a11-b436-6816d84b7f52", this.lang, "外径"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fa5a8fb4-b44c-4a11-b436-6816d84b7f52/placeHolder", this.lang, ""),
            "control": {"id":"fa5a8fb4-b44c-4a11-b436-6816d84b7f52","controltype":"text","require":false,"className":""}
        },
        {
            "id": "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
            "labelCode": "WallThickness",
            "code": "WallThickness",
            "name": this.langService.transform("QueryScheme/query-scheme-1/030df97c-5dbd-4a74-b0cf-44a52843d3b0", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/030df97c-5dbd-4a74-b0cf-44a52843d3b0/placeHolder", this.lang, ""),
            "control": {"id":"030df97c-5dbd-4a74-b0cf-44a52843d3b0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7482e385-2804-4a46-ba4c-45823309d458",
            "labelCode": "Specifications",
            "code": "Specifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7482e385-2804-4a46-ba4c-45823309d458", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7482e385-2804-4a46-ba4c-45823309d458/placeHolder", this.lang, ""),
            "control": {"id":"7482e385-2804-4a46-ba4c-45823309d458","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a7b38d6c-3919-48fc-ad7d-5327943f1b10",
            "labelCode": "ProcessCorrelation.ProcessCorrelation",
            "code": "ProcessCorrelation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a7b38d6c-3919-48fc-ad7d-5327943f1b10", this.lang, "工序关联"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a7b38d6c-3919-48fc-ad7d-5327943f1b10/placeHolder", this.lang, ""),
            "control": {"id":"a7b38d6c-3919-48fc-ad7d-5327943f1b10","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4878a965-0a73-44c6-90d4-cae2f30650af",
            "labelCode": "ProcessCorrelation.ProcessCorrelation_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4878a965-0a73-44c6-90d4-cae2f30650af", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4878a965-0a73-44c6-90d4-cae2f30650af/placeHolder", this.lang, ""),
            "control": {"id":"4878a965-0a73-44c6-90d4-cae2f30650af","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3873f982-1d3a-41ff-bf2a-7767099c6962",
            "labelCode": "ProcessCorrelation.ProcessCorrelation_MomProcessName",
            "code": "MomProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3873f982-1d3a-41ff-bf2a-7767099c6962", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3873f982-1d3a-41ff-bf2a-7767099c6962/placeHolder", this.lang, ""),
            "control": {"id":"3873f982-1d3a-41ff-bf2a-7767099c6962","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b4d4ed0b-94b6-403a-807d-0f85e627a336",
            "labelCode": "StandardProcess.StandardProcess",
            "code": "StandardProcess",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b4d4ed0b-94b6-403a-807d-0f85e627a336", this.lang, "标准工序"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b4d4ed0b-94b6-403a-807d-0f85e627a336/placeHolder", this.lang, ""),
            "control": {"id":"b4d4ed0b-94b6-403a-807d-0f85e627a336","controltype":"text","require":false,"className":""}
        },
        {
            "id": "381bfdf4-a1c8-4fed-b505-584d0dde8024",
            "labelCode": "StandardProcess.StandardProcess_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/381bfdf4-a1c8-4fed-b505-584d0dde8024", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/381bfdf4-a1c8-4fed-b505-584d0dde8024/placeHolder", this.lang, ""),
            "control": {"id":"381bfdf4-a1c8-4fed-b505-584d0dde8024","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8c79f897-8f10-4808-901a-7d39ac9b8629",
            "labelCode": "StandardProcess.StandardProcess_MomProcessName",
            "code": "MomProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8c79f897-8f10-4808-901a-7d39ac9b8629", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8c79f897-8f10-4808-901a-7d39ac9b8629/placeHolder", this.lang, ""),
            "control": {"id":"8c79f897-8f10-4808-901a-7d39ac9b8629","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6fa49272-76d9-49c2-9944-e949ab06bfa8",
            "labelCode": "Coefficient1",
            "code": "Coefficient1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6fa49272-76d9-49c2-9944-e949ab06bfa8", this.lang, "系数1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6fa49272-76d9-49c2-9944-e949ab06bfa8/placeHolder", this.lang, ""),
            "control": {"id":"6fa49272-76d9-49c2-9944-e949ab06bfa8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
            "labelCode": "Coefficient2",
            "code": "Coefficient2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/71e7954f-1ece-42c6-bdca-2a5d2049b5b9", this.lang, "系数2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/71e7954f-1ece-42c6-bdca-2a5d2049b5b9/placeHolder", this.lang, ""),
            "control": {"id":"71e7954f-1ece-42c6-bdca-2a5d2049b5b9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "19bb375e-d3b1-4d1e-9856-572f44db0779",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779/control/enumValues/false", this.lang, "false")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
            "labelCode": "WallThickness",
            "code": "WallThickness",
            "name": this.langService.transform("QueryScheme/query-scheme-1/030df97c-5dbd-4a74-b0cf-44a52843d3b0", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/030df97c-5dbd-4a74-b0cf-44a52843d3b0/placeHolder", this.lang, ""),
            "control": {"id":"030df97c-5dbd-4a74-b0cf-44a52843d3b0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
            "labelCode": "ExternalDiameter",
            "code": "ExternalDiameter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fa5a8fb4-b44c-4a11-b436-6816d84b7f52", this.lang, "外径"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fa5a8fb4-b44c-4a11-b436-6816d84b7f52/placeHolder", this.lang, ""),
            "control": {"id":"fa5a8fb4-b44c-4a11-b436-6816d84b7f52","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7482e385-2804-4a46-ba4c-45823309d458",
            "labelCode": "Specifications",
            "code": "Specifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7482e385-2804-4a46-ba4c-45823309d458", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7482e385-2804-4a46-ba4c-45823309d458/placeHolder", this.lang, ""),
            "control": {"id":"7482e385-2804-4a46-ba4c-45823309d458","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3873f982-1d3a-41ff-bf2a-7767099c6962",
            "labelCode": "ProcessCorrelation.ProcessCorrelation_MomProcessName",
            "code": "MomProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3873f982-1d3a-41ff-bf2a-7767099c6962", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3873f982-1d3a-41ff-bf2a-7767099c6962/placeHolder", this.lang, ""),
            "control": {"id":"3873f982-1d3a-41ff-bf2a-7767099c6962","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8c79f897-8f10-4808-901a-7d39ac9b8629",
            "labelCode": "StandardProcess.StandardProcess_MomProcessName",
            "code": "MomProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8c79f897-8f10-4808-901a-7d39ac9b8629", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8c79f897-8f10-4808-901a-7d39ac9b8629/placeHolder", this.lang, ""),
            "control": {"id":"8c79f897-8f10-4808-901a-7d39ac9b8629","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'PerformanceAllocation-PerformanceAllocationWH-4008731668',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}