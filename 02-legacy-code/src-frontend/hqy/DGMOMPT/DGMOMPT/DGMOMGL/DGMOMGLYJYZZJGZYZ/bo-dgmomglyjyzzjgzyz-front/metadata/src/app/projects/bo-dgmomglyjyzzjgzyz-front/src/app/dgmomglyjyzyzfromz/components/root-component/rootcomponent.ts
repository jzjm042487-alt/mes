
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
import { DGMOMGLYJYZZJGZYZRepository } from '../../models/dgmomglyjyzzjgzyzrepository';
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
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { DGMOMGLYJYZYZFromZFrmControllerService as DGMOMGLYJYZYZFromZFrmControllerService1 } from '../../services/dgmomglyjyzyzfromz_frm_controller';
import { DGMOMGLYJYZZJGZYZProxy } from '../../models/dgmomglyjyzzjgzyzproxy';
import { Modalcontainer3075dgmomglyjyzyzfromtRootComponent } from '../../externalcomponents/modalcontainer_3075/dgmomglyjyzyzfromt/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_3075' : Modalcontainer3075dgmomglyjyzyzfromtRootComponent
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
        { provide: Repository, useExisting: DGMOMGLYJYZZJGZYZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLYJYZYZFromZFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '689608f5-6432-4fff-a01a-70656d6ee059' },
        DGMOMGLYJYZZJGZYZProxy,
        DGMOMGLYJYZZJGZYZRepository,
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
        { provide: FORM_ID, useValue: "10453f6e-4fc1-42a2-9016-ef2e1ba5c9d9" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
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
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "批量删除"),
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
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelselectOpenTk1(args);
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
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "5319771b-fd95-4d8b-9692-344b963422d8",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5319771b-fd95-4d8b-9692-344b963422d8", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5319771b-fd95-4d8b-9692-344b963422d8/placeHolder", this.lang, ""),
            "control": {"id":"5319771b-fd95-4d8b-9692-344b963422d8","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "331164b7-ccf3-4ea3-9222-b78ce2049f4a",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/331164b7-ccf3-4ea3-9222-b78ce2049f4a", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/331164b7-ccf3-4ea3-9222-b78ce2049f4a/placeHolder", this.lang, ""),
            "control": {"id":"331164b7-ccf3-4ea3-9222-b78ce2049f4a","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "bb9719c3-c755-4c20-9a7e-225e93c8c0cb",
            "labelCode": "MomJobGroupCode",
            "code": "MomJobGroupCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb9719c3-c755-4c20-9a7e-225e93c8c0cb", this.lang, "作业组编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb9719c3-c755-4c20-9a7e-225e93c8c0cb/placeHolder", this.lang, ""),
            "control": {"id":"bb9719c3-c755-4c20-9a7e-225e93c8c0cb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c1ac771c-14eb-4918-9e97-e8ddf1c8187a",
            "labelCode": "MomJobGroupName",
            "code": "MomJobGroupName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c1ac771c-14eb-4918-9e97-e8ddf1c8187a", this.lang, "作业组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c1ac771c-14eb-4918-9e97-e8ddf1c8187a/placeHolder", this.lang, ""),
            "control": {"id":"c1ac771c-14eb-4918-9e97-e8ddf1c8187a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "36f3b407-ecc2-44bc-9911-3af5c3ba3e95",
            "labelCode": "MomFactoryName.MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/36f3b407-ecc2-44bc-9911-3af5c3ba3e95", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/36f3b407-ecc2-44bc-9911-3af5c3ba3e95/placeHolder", this.lang, ""),
            "control": {"id":"36f3b407-ecc2-44bc-9911-3af5c3ba3e95","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f11f45eb-65f6-4b95-9671-27fd7d2099c8",
            "labelCode": "MomFactoryName.MomFactoryName_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f11f45eb-65f6-4b95-9671-27fd7d2099c8", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f11f45eb-65f6-4b95-9671-27fd7d2099c8/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLYJYZZJGZYZ.momFactoryName_MomFactoryName_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'},
                "singleSelect": false,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "7fd45ddf-0668-44da-9b63-6ea558f7cbcc",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7fd45ddf-0668-44da-9b63-6ea558f7cbcc", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7fd45ddf-0668-44da-9b63-6ea558f7cbcc/placeHolder", this.lang, ""),
            "control": {"id":"7fd45ddf-0668-44da-9b63-6ea558f7cbcc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1a54a59e-2c13-4b75-8508-196bb5113f94",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1a54a59e-2c13-4b75-8508-196bb5113f94", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1a54a59e-2c13-4b75-8508-196bb5113f94/placeHolder", this.lang, ""),
            "control": {"id":"1a54a59e-2c13-4b75-8508-196bb5113f94","controltype":"text","require":false,"className":""}
        },
        {
            "id": "02dafa00-5888-4d44-8375-ed37d67b23d2",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02dafa00-5888-4d44-8375-ed37d67b23d2", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02dafa00-5888-4d44-8375-ed37d67b23d2/placeHolder", this.lang, ""),
            "control": {"id":"02dafa00-5888-4d44-8375-ed37d67b23d2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cef871c4-0df8-4172-a6e3-05395366c6bc",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cef871c4-0df8-4172-a6e3-05395366c6bc", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cef871c4-0df8-4172-a6e3-05395366c6bc/placeHolder", this.lang, ""),
            "control": {"id":"cef871c4-0df8-4172-a6e3-05395366c6bc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9caf35cf-7b06-401d-a665-7a0382371b62",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9caf35cf-7b06-401d-a665-7a0382371b62", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9caf35cf-7b06-401d-a665-7a0382371b62/placeHolder", this.lang, ""),
            "control": {"id":"9caf35cf-7b06-401d-a665-7a0382371b62","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d6fa2e5b-a1d2-4dc3-be84-3e7a4c8e56ef",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d6fa2e5b-a1d2-4dc3-be84-3e7a4c8e56ef", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d6fa2e5b-a1d2-4dc3-be84-3e7a4c8e56ef/placeHolder", this.lang, ""),
            "control": {"id":"d6fa2e5b-a1d2-4dc3-be84-3e7a4c8e56ef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e9220ad6-ddec-4a71-8abe-00e047e2fc6a",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e9220ad6-ddec-4a71-8abe-00e047e2fc6a", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e9220ad6-ddec-4a71-8abe-00e047e2fc6a/placeHolder", this.lang, ""),
            "control": {"id":"e9220ad6-ddec-4a71-8abe-00e047e2fc6a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "38092425-6e66-406a-8ebe-506cb9cae920",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/38092425-6e66-406a-8ebe-506cb9cae920", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/38092425-6e66-406a-8ebe-506cb9cae920/placeHolder", this.lang, ""),
            "control": {"id":"38092425-6e66-406a-8ebe-506cb9cae920","controltype":"text","require":false,"className":""}
        },
        {
            "id": "192dfaa1-50ab-4c40-af66-725a2418f28d",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/192dfaa1-50ab-4c40-af66-725a2418f28d", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/192dfaa1-50ab-4c40-af66-725a2418f28d/placeHolder", this.lang, ""),
            "control": {"id":"192dfaa1-50ab-4c40-af66-725a2418f28d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "94e5b2db-0387-41fb-8773-0db029a73fb8",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/94e5b2db-0387-41fb-8773-0db029a73fb8", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/94e5b2db-0387-41fb-8773-0db029a73fb8/placeHolder", this.lang, ""),
            "control": {"id":"94e5b2db-0387-41fb-8773-0db029a73fb8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be4eb777-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"be4eb777-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be4eb777-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"be4eb777-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "be4eb777-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"be4eb777-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be4eb777-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be4eb777-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"be4eb777-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "938bca26-a73f-444c-970c-843743d29a43",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43/control/enumValues/false", this.lang, "false")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "bb9719c3-c755-4c20-9a7e-225e93c8c0cb",
            "labelCode": "MomJobGroupCode",
            "code": "MomJobGroupCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb9719c3-c755-4c20-9a7e-225e93c8c0cb", this.lang, "作业组编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb9719c3-c755-4c20-9a7e-225e93c8c0cb/placeHolder", this.lang, ""),
            "control": {"id":"bb9719c3-c755-4c20-9a7e-225e93c8c0cb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c1ac771c-14eb-4918-9e97-e8ddf1c8187a",
            "labelCode": "MomJobGroupName",
            "code": "MomJobGroupName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c1ac771c-14eb-4918-9e97-e8ddf1c8187a", this.lang, "作业组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c1ac771c-14eb-4918-9e97-e8ddf1c8187a/placeHolder", this.lang, ""),
            "control": {"id":"c1ac771c-14eb-4918-9e97-e8ddf1c8187a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f11f45eb-65f6-4b95-9671-27fd7d2099c8",
            "labelCode": "MomFactoryName.MomFactoryName_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f11f45eb-65f6-4b95-9671-27fd7d2099c8", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f11f45eb-65f6-4b95-9671-27fd7d2099c8/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLYJYZZJGZYZ.momFactoryName_MomFactoryName_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'},
                "singleSelect": false,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'DGMOMGLYJYZYZFromZ-DGMOMGLYJYZYZFromT-1000779587',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}