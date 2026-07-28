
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
import { DGMOMGLHQYJCYQPZRepository } from '../../models/dgmomglhqyjcyqpzrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { DGMOMGLHQYJCYQPZProxy } from '../../models/dgmomglhqyjcyqpzproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYJCYQPZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '703f7ce3-f727-490a-8c87-f4e96417c313' },
        DGMOMGLHQYJCYQPZProxy,
        DGMOMGLHQYJCYQPZRepository,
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
        { provide: FORM_ID, useValue: "672b5bd4-8861-4092-8aa3-cbd3c638c1ef" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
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
                this.viewModel.rootviewmodelRemoveRows1(args);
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
    querySchemeContainerVlyv = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemecontainervlyvMainTitle = this.langService.transform("Section/query-scheme-container-vlyv/mainTitle", this.lang, "");
    SectionqueryschemecontainervlyvSubTitle = this.langService.transform("Section/query-scheme-container-vlyv/subTitle", this.lang, "");
    filterTextqueryschemevlyv = this.langService.transform("QueryScheme/query-scheme-vlyv/filterText", this.lang, "");
    QuerySolutionqueryschemevlyv = this.langService.transform("query-scheme-vlyv", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemevlyv = [
        {
            "id": "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
            "labelCode": "DetectionType",
            "code": "DetectionType",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a", this.lang, "检测类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/control/enumValues/0", this.lang, "硬度")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/control/enumValues/1", this.lang, "壁厚")
                    }]
            }
        },
        {
            "id": "36f981f7-4243-4ef0-8c99-a42adc9b3837",
            "labelCode": "LastDetectionTime",
            "code": "LastDetectionTime",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/36f981f7-4243-4ef0-8c99-a42adc9b3837", this.lang, "上次检定时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/36f981f7-4243-4ef0-8c99-a42adc9b3837/placeHolder", this.lang, ""),
            "control": {"id":"36f981f7-4243-4ef0-8c99-a42adc9b3837","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastDetectionTime","endFieldCode":"LastDetectionTime"}
        },
        {
            "id": "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
            "labelCode": "ValidityPeriod",
            "code": "ValidityPeriod",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/101e822f-f22d-430a-b2fd-7b13b1c5f8ae", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/101e822f-f22d-430a-b2fd-7b13b1c5f8ae/placeHolder", this.lang, ""),
            "control": {"id":"101e822f-f22d-430a-b2fd-7b13b1c5f8ae","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"ValidityPeriod","endFieldCode":"ValidityPeriod"}
        },
        {
            "id": "9b8544ac-c8da-4aee-8d11-a51570ac1575",
            "labelCode": "workshop.workshop",
            "code": "workshop",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/9b8544ac-c8da-4aee-8d11-a51570ac1575", this.lang, "车间名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/9b8544ac-c8da-4aee-8d11-a51570ac1575/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYJCYQPZ.workshop",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "434942f3-0992-4218-83ad-fe1166dc0b17",
            "labelCode": "MomIsOverdue",
            "code": "MomIsOverdue",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17", this.lang, "是否超期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/control/enumValues/0", this.lang, "未超期")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/control/enumValues/1", this.lang, "已超期")
                    }]
            }
        },
        {
            "id": "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
            "labelCode": "TestingInstrumCode",
            "code": "TestingInstrumCode",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/7544312a-c5dd-406e-bc3b-5c7f8e5299cc", this.lang, "仪器编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/7544312a-c5dd-406e-bc3b-5c7f8e5299cc/placeHolder", this.lang, ""),
            "control": {"id":"7544312a-c5dd-406e-bc3b-5c7f8e5299cc","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
            "labelCode": "TestingInstrumName",
            "code": "TestingInstrumName",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/fe4e0908-bda4-474a-9bdd-3ac1653e08ef", this.lang, "仪器名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/fe4e0908-bda4-474a-9bdd-3ac1653e08ef/placeHolder", this.lang, ""),
            "control": {"id":"fe4e0908-bda4-474a-9bdd-3ac1653e08ef","controltype":"text","require":false}
        },
        {
            "id": "bb181d07-5472-4690-af60-ca20e142f7ca",
            "labelCode": "TestingInstrumType",
            "code": "TestingInstrumType",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/bb181d07-5472-4690-af60-ca20e142f7ca", this.lang, "仪器型号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/bb181d07-5472-4690-af60-ca20e142f7ca/placeHolder", this.lang, ""),
            "control": {"id":"bb181d07-5472-4690-af60-ca20e142f7ca","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryschemevlyv = [
        {
            "id": "9b8544ac-c8da-4aee-8d11-a51570ac1575",
            "labelCode": "workshop.workshop",
            "code": "workshop",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/9b8544ac-c8da-4aee-8d11-a51570ac1575", this.lang, "车间名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/9b8544ac-c8da-4aee-8d11-a51570ac1575/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYJCYQPZ.workshop",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a",
            "labelCode": "DetectionType",
            "code": "DetectionType",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a", this.lang, "检测类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/control/enumValues/0", this.lang, "硬度")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/control/enumValues/1", this.lang, "壁厚")
                    }]
            }
        },
        {
            "id": "36f981f7-4243-4ef0-8c99-a42adc9b3837",
            "labelCode": "LastDetectionTime",
            "code": "LastDetectionTime",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/36f981f7-4243-4ef0-8c99-a42adc9b3837", this.lang, "上次检定时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/36f981f7-4243-4ef0-8c99-a42adc9b3837/placeHolder", this.lang, ""),
            "control": {"id":"36f981f7-4243-4ef0-8c99-a42adc9b3837","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastDetectionTime","endFieldCode":"LastDetectionTime"}
        },
        {
            "id": "101e822f-f22d-430a-b2fd-7b13b1c5f8ae",
            "labelCode": "ValidityPeriod",
            "code": "ValidityPeriod",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/101e822f-f22d-430a-b2fd-7b13b1c5f8ae", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/101e822f-f22d-430a-b2fd-7b13b1c5f8ae/placeHolder", this.lang, ""),
            "control": {"id":"101e822f-f22d-430a-b2fd-7b13b1c5f8ae","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"ValidityPeriod","endFieldCode":"ValidityPeriod"}
        },
        {
            "id": "434942f3-0992-4218-83ad-fe1166dc0b17",
            "labelCode": "MomIsOverdue",
            "code": "MomIsOverdue",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17", this.lang, "是否超期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/control/enumValues/0", this.lang, "未超期")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/control/enumValues/1", this.lang, "已超期")
                    }]
            }
        },
        {
            "id": "7544312a-c5dd-406e-bc3b-5c7f8e5299cc",
            "labelCode": "TestingInstrumCode",
            "code": "TestingInstrumCode",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/7544312a-c5dd-406e-bc3b-5c7f8e5299cc", this.lang, "仪器编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/7544312a-c5dd-406e-bc3b-5c7f8e5299cc/placeHolder", this.lang, ""),
            "control": {"id":"7544312a-c5dd-406e-bc3b-5c7f8e5299cc","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "fe4e0908-bda4-474a-9bdd-3ac1653e08ef",
            "labelCode": "TestingInstrumName",
            "code": "TestingInstrumName",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/fe4e0908-bda4-474a-9bdd-3ac1653e08ef", this.lang, "仪器名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/fe4e0908-bda4-474a-9bdd-3ac1653e08ef/placeHolder", this.lang, ""),
            "control": {"id":"fe4e0908-bda4-474a-9bdd-3ac1653e08ef","controltype":"text","require":false}
        },
        {
            "id": "bb181d07-5472-4690-af60-ca20e142f7ca",
            "labelCode": "TestingInstrumType",
            "code": "TestingInstrumType",
            "name": this.langService.transform("QueryScheme/query-scheme-vlyv/bb181d07-5472-4690-af60-ca20e142f7ca", this.lang, "仪器型号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-vlyv/bb181d07-5472-4690-af60-ca20e142f7ca/placeHolder", this.lang, ""),
            "control": {"id":"bb181d07-5472-4690-af60-ca20e142f7ca","controltype":"text","require":false}
        }]
                
                
}