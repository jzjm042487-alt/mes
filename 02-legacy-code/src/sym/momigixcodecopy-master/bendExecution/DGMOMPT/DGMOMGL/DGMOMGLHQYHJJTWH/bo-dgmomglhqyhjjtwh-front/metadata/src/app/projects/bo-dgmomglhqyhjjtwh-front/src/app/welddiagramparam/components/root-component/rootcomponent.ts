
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
import { DGMOMGLHQYHJJTWHRepository } from '../../models/dgmomglhqyhjjtwhrepository';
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
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { rootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { rootviewmodeltoolBarItemClick2Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick2handler';
import { WeldDiagramParamFrmControllerService as WeldDiagramParamFrmControllerService1 } from '../../services/welddiagramparam_frm_controller';
import { DGMOMGLHQYHJJTWHProxy } from '../../models/dgmomglhqyhjjtwhproxy';
import { Modalcontainer0668welddiagramparamwhRootComponent } from '../../externalcomponents/modalcontainer_0668/welddiagramparamwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_0668' : Modalcontainer0668welddiagramparamwhRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYHJJTWHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        WeldDiagramParamFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMGLHQYHJJTWHProxy,
        DGMOMGLHQYHJJTWHRepository,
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
        { provide: FORM_ID, useValue: "b2508a2e-4059-4abc-949d-c404c4f7aa6a" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick2Handler, multi: true },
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
                this.viewModel.rootviewmodeltoolBarItemClick1(args);
                break;
            case 'button-view': 
                this.viewModel.rootviewmodeltoolBarItemClick2(args);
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
            "id": "766d2f60-5340-4e12-b794-2c8d2b179f3f",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/766d2f60-5340-4e12-b794-2c8d2b179f3f", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/766d2f60-5340-4e12-b794-2c8d2b179f3f/placeHolder", this.lang, ""),
            "control": {"id":"766d2f60-5340-4e12-b794-2c8d2b179f3f","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "6908a551-8771-4fec-85a7-f596deda64cd",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6908a551-8771-4fec-85a7-f596deda64cd", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6908a551-8771-4fec-85a7-f596deda64cd/placeHolder", this.lang, ""),
            "control": {"id":"6908a551-8771-4fec-85a7-f596deda64cd","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "0c93eb42-88e2-45d2-965e-c652fe502451",
            "labelCode": "MomDiagram",
            "code": "MomDiagram",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0c93eb42-88e2-45d2-965e-c652fe502451", this.lang, "简图编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0c93eb42-88e2-45d2-965e-c652fe502451/placeHolder", this.lang, ""),
            "control": {"id":"0c93eb42-88e2-45d2-965e-c652fe502451","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5b46f853-d6aa-40e7-b390-e679437439dc",
            "labelCode": "MomPipelength",
            "code": "MomPipelength",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5b46f853-d6aa-40e7-b390-e679437439dc", this.lang, "管子长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5b46f853-d6aa-40e7-b390-e679437439dc/placeHolder", this.lang, ""),
            "control": {"id":"5b46f853-d6aa-40e7-b390-e679437439dc","controltype":"single-number","require":false,"textAlign":"left","precision":2,"isBigNumber":false,"className":"","minValue":0}
        },
        {
            "id": "b2706e88-f916-4b8e-b4c9-339290e3bfef",
            "labelCode": "MomGasCutting",
            "code": "MomGasCutting",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b2706e88-f916-4b8e-b4c9-339290e3bfef", this.lang, "气割形式"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b2706e88-f916-4b8e-b4c9-339290e3bfef/placeHolder", this.lang, ""),
            "control": {"id":"b2706e88-f916-4b8e-b4c9-339290e3bfef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9967ae3f-da73-4de9-b192-46e5af74be8e",
            "labelCode": "MomWeldPos1",
            "code": "MomWeldPos1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9967ae3f-da73-4de9-b192-46e5af74be8e", this.lang, "焊接位置1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9967ae3f-da73-4de9-b192-46e5af74be8e/placeHolder", this.lang, ""),
            "control": {"id":"9967ae3f-da73-4de9-b192-46e5af74be8e","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "1e73ae63-5183-49b0-862e-945f6cc39c96",
            "labelCode": "MomPitch",
            "code": "MomPitch",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1e73ae63-5183-49b0-862e-945f6cc39c96", this.lang, "节距"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1e73ae63-5183-49b0-862e-945f6cc39c96/placeHolder", this.lang, ""),
            "control": {"id":"1e73ae63-5183-49b0-862e-945f6cc39c96","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "d16337fe-aaa5-4ad4-b099-640199302c37",
            "labelCode": "MomSlope",
            "code": "MomSlope",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d16337fe-aaa5-4ad4-b099-640199302c37", this.lang, "斜率"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d16337fe-aaa5-4ad4-b099-640199302c37/placeHolder", this.lang, ""),
            "control": {"id":"d16337fe-aaa5-4ad4-b099-640199302c37","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "2857a692-0b6f-43cb-b66a-ab94effef774",
            "labelCode": "MomCreateEdit",
            "code": "MomCreateEdit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2857a692-0b6f-43cb-b66a-ab94effef774", this.lang, "数据新增和更新的人和时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2857a692-0b6f-43cb-b66a-ab94effef774/placeHolder", this.lang, ""),
            "control": {"id":"2857a692-0b6f-43cb-b66a-ab94effef774","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d4a4422f-7a54-4552-8c6e-8cb60fa904be",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "35350b32-4a6a-4616-ae91-6d9a217dac98",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "b091f18d-48dd-4fc6-9fd8-0bf62f4cf9d6",
            "labelCode": "MomWeldPos2",
            "code": "MomWeldPos2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b091f18d-48dd-4fc6-9fd8-0bf62f4cf9d6", this.lang, "焊接位置2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b091f18d-48dd-4fc6-9fd8-0bf62f4cf9d6/placeHolder", this.lang, ""),
            "control": {"id":"b091f18d-48dd-4fc6-9fd8-0bf62f4cf9d6","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "d95e1790-f555-4d17-a081-d2706759ce67",
            "labelCode": "MomFlatSteelOrientation",
            "code": "MomFlatSteelOrientation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67", this.lang, "扁钢方位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "SX",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/SX", this.lang, "上下")
                    },
                    {
                        "value": "ZY",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/ZY", this.lang, "左右")
                    },
                    {
                        "value": "XS",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/XS", this.lang, "下上")
                    },
                    {
                        "value": "YZ",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/YZ", this.lang, "右左")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "0c93eb42-88e2-45d2-965e-c652fe502451",
            "labelCode": "MomDiagram",
            "code": "MomDiagram",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0c93eb42-88e2-45d2-965e-c652fe502451", this.lang, "简图编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0c93eb42-88e2-45d2-965e-c652fe502451/placeHolder", this.lang, ""),
            "control": {"id":"0c93eb42-88e2-45d2-965e-c652fe502451","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5b46f853-d6aa-40e7-b390-e679437439dc",
            "labelCode": "MomPipelength",
            "code": "MomPipelength",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5b46f853-d6aa-40e7-b390-e679437439dc", this.lang, "管子长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5b46f853-d6aa-40e7-b390-e679437439dc/placeHolder", this.lang, ""),
            "control": {"id":"5b46f853-d6aa-40e7-b390-e679437439dc","controltype":"single-number","require":false,"textAlign":"left","precision":2,"isBigNumber":false,"className":"","minValue":0}
        }]
                
                

    @NgSubscription({
        name: 'SaveClilk',
        token: 'WeldDiagramParam-WeldDiagramParamWH-2882634334',
    })
    public SaveClilk(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}