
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

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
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
import { DGMOMGLHQYGSPZBRepository } from '../../models/dgmomglhqygspzbrepository';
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
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { DGMOMGLHQYGSPZBProxy } from '../../models/dgmomglhqygspzbproxy';
import { Modalcontainer3945gstzwhRootComponent } from '../../externalcomponents/modalcontainer_3945/gstzwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_3945' : Modalcontainer3945gstzwhRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYGSPZBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '632e807a-63da-4cc0-ad36-ba9d564461ea' },
        DGMOMGLHQYGSPZBProxy,
        DGMOMGLHQYGSPZBRepository,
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
        { provide: FORM_ID, useValue: "43e41b92-5efb-4538-a8e6-ec6519fb5c04" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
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
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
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
    querySchemeContainerVf0i = {
        position: 'inHead',
        contents: [
        ]
    };
    Sectionqueryschemecontainervf0iMainTitle = this.langService.transform("Section/query-scheme-container-vf0i/mainTitle", this.lang, "");
    Sectionqueryschemecontainervf0iSubTitle = this.langService.transform("Section/query-scheme-container-vf0i/subTitle", this.lang, "");
    QuerySolutionqueryschemevf0i = this.langService.transform("query-scheme-vf0i", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemevf0i = [
        {
            "id": "2679efc7-0a14-432e-87c0-97a952fe9f82",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/2679efc7-0a14-432e-87c0-97a952fe9f82", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/2679efc7-0a14-432e-87c0-97a952fe9f82/placeHolder", this.lang, ""),
            "control": {"id":"2679efc7-0a14-432e-87c0-97a952fe9f82","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5940f75f-ed69-42b4-ad27-cda06e4353df",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/5940f75f-ed69-42b4-ad27-cda06e4353df", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/5940f75f-ed69-42b4-ad27-cda06e4353df/placeHolder", this.lang, ""),
            "control": {"id":"5940f75f-ed69-42b4-ad27-cda06e4353df","controltype":"text","require":false}
        },
        {
            "id": "2c5a006e-642c-4a6e-969f-121684145278",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
            "code": "componentDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/2c5a006e-642c-4a6e-969f-121684145278", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/2c5a006e-642c-4a6e-969f-121684145278/placeHolder", this.lang, ""),
            "control": {"id":"2c5a006e-642c-4a6e-969f-121684145278","controltype":"text","require":false}
        },
        {
            "id": "249b50fd-1265-439d-8556-85d6f2d305dc",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processName",
            "code": "processName",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/249b50fd-1265-439d-8556-85d6f2d305dc", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/249b50fd-1265-439d-8556-85d6f2d305dc/placeHolder", this.lang, ""),
            "control": {"id":"249b50fd-1265-439d-8556-85d6f2d305dc","controltype":"text","require":false}
        },
        {
            "id": "ada282aa-10fc-414b-9722-68c39300376f",
            "labelCode": "MomAuditStatus",
            "code": "MomAuditStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f", this.lang, "审核状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/0", this.lang, "未审核")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/1", this.lang, "审核通过")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/2", this.lang, "驳回")
                    }]
            }
        },
        {
            "id": "795fc190-f00e-4023-8203-16692ee2a376",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
            "code": "processNo",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/795fc190-f00e-4023-8203-16692ee2a376", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/795fc190-f00e-4023-8203-16692ee2a376/placeHolder", this.lang, ""),
            "control": {"id":"795fc190-f00e-4023-8203-16692ee2a376","controltype":"text","require":false}
        },
        {
            "id": "61592c71-ef06-410a-b6a7-00b360ef2609",
            "labelCode": "MomAdjustTime",
            "code": "MomAdjustTime",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/61592c71-ef06-410a-b6a7-00b360ef2609", this.lang, "调整时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/61592c71-ef06-410a-b6a7-00b360ef2609/placeHolder", this.lang, ""),
            "control": {"id":"61592c71-ef06-410a-b6a7-00b360ef2609","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/8fcf7df8-d078-4e0d-951d-bea6de2b01d0", this.lang, "流程号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/8fcf7df8-d078-4e0d-951d-bea6de2b01d0/placeHolder", this.lang, ""),
            "control": {"id":"8fcf7df8-d078-4e0d-951d-bea6de2b01d0","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryschemevf0i = [
        {
            "id": "2679efc7-0a14-432e-87c0-97a952fe9f82",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/2679efc7-0a14-432e-87c0-97a952fe9f82", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/2679efc7-0a14-432e-87c0-97a952fe9f82/placeHolder", this.lang, ""),
            "control": {"id":"2679efc7-0a14-432e-87c0-97a952fe9f82","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5940f75f-ed69-42b4-ad27-cda06e4353df",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/5940f75f-ed69-42b4-ad27-cda06e4353df", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/5940f75f-ed69-42b4-ad27-cda06e4353df/placeHolder", this.lang, ""),
            "control": {"id":"5940f75f-ed69-42b4-ad27-cda06e4353df","controltype":"text","require":false}
        },
        {
            "id": "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/8fcf7df8-d078-4e0d-951d-bea6de2b01d0", this.lang, "流程号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/8fcf7df8-d078-4e0d-951d-bea6de2b01d0/placeHolder", this.lang, ""),
            "control": {"id":"8fcf7df8-d078-4e0d-951d-bea6de2b01d0","controltype":"text","require":false}
        },
        {
            "id": "2c5a006e-642c-4a6e-969f-121684145278",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
            "code": "componentDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/2c5a006e-642c-4a6e-969f-121684145278", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/2c5a006e-642c-4a6e-969f-121684145278/placeHolder", this.lang, ""),
            "control": {"id":"2c5a006e-642c-4a6e-969f-121684145278","controltype":"text","require":false}
        },
        {
            "id": "ada282aa-10fc-414b-9722-68c39300376f",
            "labelCode": "MomAuditStatus",
            "code": "MomAuditStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f", this.lang, "审核状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/0", this.lang, "未审核")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/1", this.lang, "审核通过")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/2", this.lang, "驳回")
                    }]
            }
        },
        {
            "id": "61592c71-ef06-410a-b6a7-00b360ef2609",
            "labelCode": "MomAdjustTime",
            "code": "MomAdjustTime",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/61592c71-ef06-410a-b6a7-00b360ef2609", this.lang, "调整时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/61592c71-ef06-410a-b6a7-00b360ef2609/placeHolder", this.lang, ""),
            "control": {"id":"61592c71-ef06-410a-b6a7-00b360ef2609","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "795fc190-f00e-4023-8203-16692ee2a376",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
            "code": "processNo",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/795fc190-f00e-4023-8203-16692ee2a376", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/795fc190-f00e-4023-8203-16692ee2a376/placeHolder", this.lang, ""),
            "control": {"id":"795fc190-f00e-4023-8203-16692ee2a376","controltype":"text","require":false}
        },
        {
            "id": "249b50fd-1265-439d-8556-85d6f2d305dc",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processName",
            "code": "processName",
            "name": this.langService.transform("QueryScheme/query-scheme-vf0i/249b50fd-1265-439d-8556-85d6f2d305dc", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vf0i/249b50fd-1265-439d-8556-85d6f2d305dc/placeHolder", this.lang, ""),
            "control": {"id":"249b50fd-1265-439d-8556-85d6f2d305dc","controltype":"text","require":false}
        }]
                
                
}