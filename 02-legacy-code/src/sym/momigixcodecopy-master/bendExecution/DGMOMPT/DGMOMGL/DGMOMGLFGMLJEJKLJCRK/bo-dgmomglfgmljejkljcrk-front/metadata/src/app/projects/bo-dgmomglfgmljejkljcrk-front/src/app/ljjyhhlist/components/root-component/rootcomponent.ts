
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
import { LJJYHHJLRepository } from '../../models/ljjyhhjlrepository';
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
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { toolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { rootviewmodelmyload1Handler } from '../../viewmodels/handlers/rootviewmodelmyload1handler';
import { rootviewmodelmysearch1Handler } from '../../viewmodels/handlers/rootviewmodelmysearch1handler';
import { rootviewmodelCancel1Handler } from '../../viewmodels/handlers/rootviewmodelcancel1handler';
import { rootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { LJJYHHLISTFrmControllerService as LJJYHHLISTFrmControllerService1 } from '../../services/ljjyhhlist_frm_controller';
import { LJJYHHJLProxy } from '../../models/ljjyhhjlproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: LJJYHHJLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        LJJYHHLISTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'd363988a-c135-4fc8-9f17-6076777fa96e' },
        LJJYHHJLProxy,
        LJJYHHJLRepository,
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
        { provide: FORM_ID, useValue: "d0419d54-acf3-411d-9aa4-4f67ebe84c05" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmyload1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmysearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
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
        this.viewModel.Load1(); 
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
        "id": "toolBarItem-jb6a",
        "text": this.langService.transform("toolBarItem-jb6a", this.lang, "还回"),
        "resourceId": "toolBarItem-jb6a",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-2zt5",
        "text": this.langService.transform("toolBarItem-2zt5", this.lang, "测试"),
        "resourceId": "toolBarItem-2zt5",
        "isDP": false,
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
        'toolBarItem-jb6a': false,
        'toolBarItem-2zt5': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': true,
        'button-save': false,
        'button-cancel': true,
        'button-delete': false,
        'toolBarItem-jb6a': true,
        'toolBarItem-2zt5': false,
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
            case 'toolBarItem-jb6a': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'toolBarItem-2zt5': 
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
    querySchemeContainerGjat = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemecontainergjatMainTitle = this.langService.transform("Section/query-scheme-container-gjat/mainTitle", this.lang, "");
    SectionqueryschemecontainergjatSubTitle = this.langService.transform("Section/query-scheme-container-gjat/subTitle", this.lang, "");
    filterTextqueryschemegjat = this.langService.transform("QueryScheme/query-scheme-gjat/filterText", this.lang, "");
    QuerySolutionqueryschemegjat = this.langService.transform("query-scheme-gjat", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemegjat = [
        {
            "id": "d2fd2538-e2e5-4917-a71a-be4c80939183",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/d2fd2538-e2e5-4917-a71a-be4c80939183", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/d2fd2538-e2e5-4917-a71a-be4c80939183/placeHolder", this.lang, ""),
            "control": {"id":"d2fd2538-e2e5-4917-a71a-be4c80939183","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
            "labelCode": "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/46d04ccf-f862-4272-84ce-e1e406a5ab9f", this.lang, "借出工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/46d04ccf-f862-4272-84ce-e1e406a5ab9f/placeHolder", this.lang, ""),
            "control": {"id":"46d04ccf-f862-4272-84ce-e1e406a5ab9f","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "083ce436-42f6-4a96-85af-6dffae17d89e",
            "labelCode": "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/083ce436-42f6-4a96-85af-6dffae17d89e", this.lang, "借出部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/083ce436-42f6-4a96-85af-6dffae17d89e/placeHolder", this.lang, ""),
            "control": {"id":"083ce436-42f6-4a96-85af-6dffae17d89e","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
            "labelCode": "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/cd053dd6-16cb-4883-bc53-1ed7a65063f9", this.lang, "借用工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/cd053dd6-16cb-4883-bc53-1ed7a65063f9/placeHolder", this.lang, ""),
            "control": {"id":"cd053dd6-16cb-4883-bc53-1ed7a65063f9","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "b4099a82-ebcd-4673-9027-094bf4c10760",
            "labelCode": "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/b4099a82-ebcd-4673-9027-094bf4c10760", this.lang, "借用部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/b4099a82-ebcd-4673-9027-094bf4c10760/placeHolder", this.lang, ""),
            "control": {"id":"b4099a82-ebcd-4673-9027-094bf4c10760","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/8c67a16f-0d10-4873-ac3f-5663a5b29b27", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/8c67a16f-0d10-4873-ac3f-5663a5b29b27/placeHolder", this.lang, ""),
            "control": {"id":"8c67a16f-0d10-4873-ac3f-5663a5b29b27","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "96a3a23e-176e-482f-8309-eb3312276e97",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/96a3a23e-176e-482f-8309-eb3312276e97", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/96a3a23e-176e-482f-8309-eb3312276e97/placeHolder", this.lang, ""),
            "control": {"id":"96a3a23e-176e-482f-8309-eb3312276e97","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
    presetFieldConfigsqueryschemegjat = [
        {
            "id": "d2fd2538-e2e5-4917-a71a-be4c80939183",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/d2fd2538-e2e5-4917-a71a-be4c80939183", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/d2fd2538-e2e5-4917-a71a-be4c80939183/placeHolder", this.lang, ""),
            "control": {"id":"d2fd2538-e2e5-4917-a71a-be4c80939183","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "46d04ccf-f862-4272-84ce-e1e406a5ab9f",
            "labelCode": "MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/46d04ccf-f862-4272-84ce-e1e406a5ab9f", this.lang, "借出工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/46d04ccf-f862-4272-84ce-e1e406a5ab9f/placeHolder", this.lang, ""),
            "control": {"id":"46d04ccf-f862-4272-84ce-e1e406a5ab9f","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "083ce436-42f6-4a96-85af-6dffae17d89e",
            "labelCode": "MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/083ce436-42f6-4a96-85af-6dffae17d89e", this.lang, "借出部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/083ce436-42f6-4a96-85af-6dffae17d89e/placeHolder", this.lang, ""),
            "control": {"id":"083ce436-42f6-4a96-85af-6dffae17d89e","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "cd053dd6-16cb-4883-bc53-1ed7a65063f9",
            "labelCode": "MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/cd053dd6-16cb-4883-bc53-1ed7a65063f9", this.lang, "借用工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/cd053dd6-16cb-4883-bc53-1ed7a65063f9/placeHolder", this.lang, ""),
            "control": {"id":"cd053dd6-16cb-4883-bc53-1ed7a65063f9","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "b4099a82-ebcd-4673-9027-094bf4c10760",
            "labelCode": "MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/b4099a82-ebcd-4673-9027-094bf4c10760", this.lang, "借用部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/b4099a82-ebcd-4673-9027-094bf4c10760/placeHolder", this.lang, ""),
            "control": {"id":"b4099a82-ebcd-4673-9027-094bf4c10760","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "8c67a16f-0d10-4873-ac3f-5663a5b29b27",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/8c67a16f-0d10-4873-ac3f-5663a5b29b27", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/8c67a16f-0d10-4873-ac3f-5663a5b29b27/placeHolder", this.lang, ""),
            "control": {"id":"8c67a16f-0d10-4873-ac3f-5663a5b29b27","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "96a3a23e-176e-482f-8309-eb3312276e97",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("QueryScheme/query-scheme-gjat/96a3a23e-176e-482f-8309-eb3312276e97", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-gjat/96a3a23e-176e-482f-8309-eb3312276e97/placeHolder", this.lang, ""),
            "control": {"id":"96a3a23e-176e-482f-8309-eb3312276e97","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
                
                
}