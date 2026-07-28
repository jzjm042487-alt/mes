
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
import { KeyprocessmanhqyVoRepository } from '../../models/keyprocessmanhqyvorepository';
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
import { KeyprocessmanhqyVoProxy } from '../../models/keyprocessmanhqyvoproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: KeyprocessmanhqyVoRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '13fdbbd3-c8f7-4c73-ab96-8b38daaa72ec' },
        KeyprocessmanhqyVoProxy,
        KeyprocessmanhqyVoRepository,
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
        { provide: FORM_ID, useValue: "99ba826e-fa6a-453b-b619-b3c26ec49354" },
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
            "id": "05b526a1-f73b-4b75-8e6c-14986ea1fc27",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/05b526a1-f73b-4b75-8e6c-14986ea1fc27", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/05b526a1-f73b-4b75-8e6c-14986ea1fc27/placeHolder", this.lang, ""),
            "control": {"id":"05b526a1-f73b-4b75-8e6c-14986ea1fc27","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a80bf06f-cc48-4350-9548-c82541c849cc",
            "labelCode": "jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a80bf06f-cc48-4350-9548-c82541c849cc", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a80bf06f-cc48-4350-9548-c82541c849cc/placeHolder", this.lang, ""),
            "control": {"id":"a80bf06f-cc48-4350-9548-c82541c849cc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
            "labelCode": "PartDrawNumber",
            "code": "PartDrawNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54f551a3-3c79-4cb9-9910-c865bd1f69f7", this.lang, "部件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54f551a3-3c79-4cb9-9910-c865bd1f69f7/placeHolder", this.lang, ""),
            "control": {"id":"54f551a3-3c79-4cb9-9910-c865bd1f69f7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
            "labelCode": "CompdrawNumber",
            "code": "CompdrawNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c2e1fdb3-c4df-4c4a-b847-a910d72e88fb", this.lang, "零件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c2e1fdb3-c4df-4c4a-b847-a910d72e88fb/placeHolder", this.lang, ""),
            "control": {"id":"c2e1fdb3-c4df-4c4a-b847-a910d72e88fb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fa127746-6e97-4c89-a009-339c08c5cc54",
            "labelCode": "ProcessNumber",
            "code": "ProcessNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fa127746-6e97-4c89-a009-339c08c5cc54", this.lang, "流程号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fa127746-6e97-4c89-a009-339c08c5cc54/placeHolder", this.lang, ""),
            "control": {"id":"fa127746-6e97-4c89-a009-339c08c5cc54","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bc589e7c-8316-40ea-bc28-30961f391389",
            "labelCode": "WorkCenter",
            "code": "WorkCenter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bc589e7c-8316-40ea-bc28-30961f391389", this.lang, "工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bc589e7c-8316-40ea-bc28-30961f391389/placeHolder", this.lang, ""),
            "control": {"id":"bc589e7c-8316-40ea-bc28-30961f391389","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cc10869f-aaf0-43c0-b5a6-aa6ed381d91b",
            "labelCode": "Specifications",
            "code": "Specifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cc10869f-aaf0-43c0-b5a6-aa6ed381d91b", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cc10869f-aaf0-43c0-b5a6-aa6ed381d91b/placeHolder", this.lang, ""),
            "control": {"id":"cc10869f-aaf0-43c0-b5a6-aa6ed381d91b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "26e7adfa-c7aa-4329-aea6-c12c94da3bb6",
            "labelCode": "Weight",
            "code": "Weight",
            "name": this.langService.transform("QueryScheme/query-scheme-1/26e7adfa-c7aa-4329-aea6-c12c94da3bb6", this.lang, "重量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/26e7adfa-c7aa-4329-aea6-c12c94da3bb6/placeHolder", this.lang, ""),
            "control": {"id":"26e7adfa-c7aa-4329-aea6-c12c94da3bb6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "58e98b24-309e-47e8-9925-ad83e9b283af",
            "labelCode": "MaterialQuality",
            "code": "MaterialQuality",
            "name": this.langService.transform("QueryScheme/query-scheme-1/58e98b24-309e-47e8-9925-ad83e9b283af", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/58e98b24-309e-47e8-9925-ad83e9b283af/placeHolder", this.lang, ""),
            "control": {"id":"58e98b24-309e-47e8-9925-ad83e9b283af","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b",
            "labelCode": "Len",
            "code": "Len",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b", this.lang, "长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b/placeHolder", this.lang, ""),
            "control": {"id":"c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0385076e-bd97-4fe4-8182-2f7ddbaabbfe",
            "labelCode": "CuttingMaterials",
            "code": "CuttingMaterials",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0385076e-bd97-4fe4-8182-2f7ddbaabbfe", this.lang, "下料"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0385076e-bd97-4fe4-8182-2f7ddbaabbfe/placeHolder", this.lang, ""),
            "control": {"id":"0385076e-bd97-4fe4-8182-2f7ddbaabbfe","controltype":"text","require":false,"className":""}
        },
        {
            "id": "30b4502f-de97-48e1-a6c1-b59437dcb6e3",
            "labelCode": "BevelingProcessing",
            "code": "BevelingProcessing",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30b4502f-de97-48e1-a6c1-b59437dcb6e3", this.lang, "坡口加工"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30b4502f-de97-48e1-a6c1-b59437dcb6e3/placeHolder", this.lang, ""),
            "control": {"id":"30b4502f-de97-48e1-a6c1-b59437dcb6e3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "31f8d50f-802a-4f51-9490-2b04a266337b",
            "labelCode": "SplicingWelding",
            "code": "SplicingWelding",
            "name": this.langService.transform("QueryScheme/query-scheme-1/31f8d50f-802a-4f51-9490-2b04a266337b", this.lang, "拼焊"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/31f8d50f-802a-4f51-9490-2b04a266337b/placeHolder", this.lang, ""),
            "control": {"id":"31f8d50f-802a-4f51-9490-2b04a266337b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e967a3b6-19ab-4350-8898-d53d3f2e4c55",
            "labelCode": "DrawHoleLines",
            "code": "DrawHoleLines",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e967a3b6-19ab-4350-8898-d53d3f2e4c55", this.lang, "划孔线"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e967a3b6-19ab-4350-8898-d53d3f2e4c55/placeHolder", this.lang, ""),
            "control": {"id":"e967a3b6-19ab-4350-8898-d53d3f2e4c55","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f045f6da-87ac-47f7-98e7-adf8ab2a04c4",
            "labelCode": "DrillBorHoles",
            "code": "DrillBorHoles",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f045f6da-87ac-47f7-98e7-adf8ab2a04c4", this.lang, "钻镗孔"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f045f6da-87ac-47f7-98e7-adf8ab2a04c4/placeHolder", this.lang, ""),
            "control": {"id":"f045f6da-87ac-47f7-98e7-adf8ab2a04c4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a0173d08-ee06-43ad-977d-14574fce7cd7",
            "labelCode": "CircumferentialWeld",
            "code": "CircumferentialWeld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a0173d08-ee06-43ad-977d-14574fce7cd7", this.lang, "环焊"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a0173d08-ee06-43ad-977d-14574fce7cd7/placeHolder", this.lang, ""),
            "control": {"id":"a0173d08-ee06-43ad-977d-14574fce7cd7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d0124f63-f371-45c9-a55c-dabd6c9cb499",
            "labelCode": "InstallEarPlates",
            "code": "InstallEarPlates",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d0124f63-f371-45c9-a55c-dabd6c9cb499", this.lang, "装耳板"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d0124f63-f371-45c9-a55c-dabd6c9cb499/placeHolder", this.lang, ""),
            "control": {"id":"d0124f63-f371-45c9-a55c-dabd6c9cb499","controltype":"text","require":false,"className":""}
        },
        {
            "id": "df93e5c0-eef5-4d84-be87-658785154382",
            "labelCode": "InstallLargePipes",
            "code": "InstallLargePipes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/df93e5c0-eef5-4d84-be87-658785154382", this.lang, "装大管"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/df93e5c0-eef5-4d84-be87-658785154382/placeHolder", this.lang, ""),
            "control": {"id":"df93e5c0-eef5-4d84-be87-658785154382","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0b977464-4f19-4225-8100-744dfdfcbcfe",
            "labelCode": "InstallSmallPipes",
            "code": "InstallSmallPipes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0b977464-4f19-4225-8100-744dfdfcbcfe", this.lang, "装小管"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0b977464-4f19-4225-8100-744dfdfcbcfe/placeHolder", this.lang, ""),
            "control": {"id":"0b977464-4f19-4225-8100-744dfdfcbcfe","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63419eec-86cd-4319-94d3-f08eeb80f00d",
            "labelCode": "InstallAccessories",
            "code": "InstallAccessories",
            "name": this.langService.transform("QueryScheme/query-scheme-1/63419eec-86cd-4319-94d3-f08eeb80f00d", this.lang, "装附件"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/63419eec-86cd-4319-94d3-f08eeb80f00d/placeHolder", this.lang, ""),
            "control": {"id":"63419eec-86cd-4319-94d3-f08eeb80f00d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "225f6c9b-f1bc-43ca-869f-48313d23cb52",
            "labelCode": "InstallWaterPressureCover",
            "code": "InstallWaterPressureCover",
            "name": this.langService.transform("QueryScheme/query-scheme-1/225f6c9b-f1bc-43ca-869f-48313d23cb52", this.lang, "装水压端盖"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/225f6c9b-f1bc-43ca-869f-48313d23cb52/placeHolder", this.lang, ""),
            "control": {"id":"225f6c9b-f1bc-43ca-869f-48313d23cb52","controltype":"text","require":false,"className":""}
        },
        {
            "id": "429b9781-e1e4-4cfa-8fde-73d89d9866c6",
            "labelCode": "HeatTreatment",
            "code": "HeatTreatment",
            "name": this.langService.transform("QueryScheme/query-scheme-1/429b9781-e1e4-4cfa-8fde-73d89d9866c6", this.lang, "热处理"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/429b9781-e1e4-4cfa-8fde-73d89d9866c6/placeHolder", this.lang, ""),
            "control": {"id":"429b9781-e1e4-4cfa-8fde-73d89d9866c6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8a977938-5be2-4b88-96c5-81b0e6b845ea",
            "labelCode": "WaterPressureTest",
            "code": "WaterPressureTest",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8a977938-5be2-4b88-96c5-81b0e6b845ea", this.lang, "水压实验"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8a977938-5be2-4b88-96c5-81b0e6b845ea/placeHolder", this.lang, ""),
            "control": {"id":"8a977938-5be2-4b88-96c5-81b0e6b845ea","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "a80bf06f-cc48-4350-9548-c82541c849cc",
            "labelCode": "jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a80bf06f-cc48-4350-9548-c82541c849cc", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a80bf06f-cc48-4350-9548-c82541c849cc/placeHolder", this.lang, ""),
            "control": {"id":"a80bf06f-cc48-4350-9548-c82541c849cc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "54f551a3-3c79-4cb9-9910-c865bd1f69f7",
            "labelCode": "PartDrawNumber",
            "code": "PartDrawNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54f551a3-3c79-4cb9-9910-c865bd1f69f7", this.lang, "部件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54f551a3-3c79-4cb9-9910-c865bd1f69f7/placeHolder", this.lang, ""),
            "control": {"id":"54f551a3-3c79-4cb9-9910-c865bd1f69f7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c2e1fdb3-c4df-4c4a-b847-a910d72e88fb",
            "labelCode": "CompdrawNumber",
            "code": "CompdrawNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c2e1fdb3-c4df-4c4a-b847-a910d72e88fb", this.lang, "零件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c2e1fdb3-c4df-4c4a-b847-a910d72e88fb/placeHolder", this.lang, ""),
            "control": {"id":"c2e1fdb3-c4df-4c4a-b847-a910d72e88fb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fa127746-6e97-4c89-a009-339c08c5cc54",
            "labelCode": "ProcessNumber",
            "code": "ProcessNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fa127746-6e97-4c89-a009-339c08c5cc54", this.lang, "流程号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fa127746-6e97-4c89-a009-339c08c5cc54/placeHolder", this.lang, ""),
            "control": {"id":"fa127746-6e97-4c89-a009-339c08c5cc54","controltype":"text","require":false,"className":""}
        }]
                
                
}