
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
import { DGMOMGLHQYGXKYSJRepository } from '../../models/dgmomglhqygxkysjrepository';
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
import { DGMOMGLHQYGXKYSJProxy } from '../../models/dgmomglhqygxkysjproxy';
import { Modalcontainer9300processstimecardRootComponent } from '../../externalcomponents/modalcontainer_9300/processstimecard/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_9300' : Modalcontainer9300processstimecardRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYGXKYSJRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '6151a05e-d391-433e-be9d-a1f5d0c37510' },
        DGMOMGLHQYGXKYSJProxy,
        DGMOMGLHQYGXKYSJRepository,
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
        { provide: FORM_ID, useValue: "cbab016b-154d-4766-bd90-10c28a23d541" },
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
        'button-edit': false,
        'button-view': false,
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
            case 'button-view': 
                this.viewModel.View1(args);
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
            "id": "834a7b98-f25e-40ee-a78f-c40aa83a52a6",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/834a7b98-f25e-40ee-a78f-c40aa83a52a6", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/834a7b98-f25e-40ee-a78f-c40aa83a52a6/placeHolder", this.lang, ""),
            "control": {"id":"834a7b98-f25e-40ee-a78f-c40aa83a52a6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b5cee439-506b-437a-af1d-a97c6406d878",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b5cee439-506b-437a-af1d-a97c6406d878", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b5cee439-506b-437a-af1d-a97c6406d878/placeHolder", this.lang, ""),
            "control": {"id":"b5cee439-506b-437a-af1d-a97c6406d878","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "f983d68f-02e9-4049-8bc2-1133913f5665",
            "labelCode": "ProcessName",
            "code": "ProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/0", this.lang, "机焊")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/1", this.lang, "手氩")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/2", this.lang, "机弯单R")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/3", this.lang, "机弯双R")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/4", this.lang, "手弯")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/5", this.lang, "装配")
                    }]
            }
        },
        {
            "id": "0675c360-44bd-4ef1-97b9-10af8cf4ed56",
            "labelCode": "ProcessType",
            "code": "ProcessType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56", this.lang, "工序类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/control/enumValues/0", this.lang, "人工工序")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/control/enumValues/1", this.lang, "设备工序")
                    }]
            }
        },
        {
            "id": "0cdfd411-0b55-4f32-89f7-08d0e329a966",
            "labelCode": "NumberOfDevices",
            "code": "NumberOfDevices",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0cdfd411-0b55-4f32-89f7-08d0e329a966", this.lang, "设备台数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0cdfd411-0b55-4f32-89f7-08d0e329a966/placeHolder", this.lang, ""),
            "control": {"id":"0cdfd411-0b55-4f32-89f7-08d0e329a966","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "cf93b6ed-d48f-43d7-8c35-14939c4d92da",
            "labelCode": "Classes",
            "code": "Classes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da", this.lang, "班次"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/0", this.lang, "一班")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/1", this.lang, "两班")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/2", this.lang, "三班")
                    }]
            }
        },
        {
            "id": "c4318c87-6355-4363-a908-cbd8705c1e18",
            "labelCode": "ClassesTime",
            "code": "ClassesTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c4318c87-6355-4363-a908-cbd8705c1e18", this.lang, "每班时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c4318c87-6355-4363-a908-cbd8705c1e18/placeHolder", this.lang, ""),
            "control": {"id":"c4318c87-6355-4363-a908-cbd8705c1e18","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "9f73acf2-fabf-47fa-a067-625b01f8070b",
            "labelCode": "ClassesNumber",
            "code": "ClassesNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f73acf2-fabf-47fa-a067-625b01f8070b", this.lang, "班组数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f73acf2-fabf-47fa-a067-625b01f8070b/placeHolder", this.lang, ""),
            "control": {"id":"9f73acf2-fabf-47fa-a067-625b01f8070b","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "a15f2222-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"a15f2222-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a15f2222-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"a15f2222-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "a15f2222-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"a15f2222-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a15f2222-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a15f2222-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"a15f2222-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb/control/enumValues/false", this.lang, "false")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "f983d68f-02e9-4049-8bc2-1133913f5665",
            "labelCode": "ProcessName",
            "code": "ProcessName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/0", this.lang, "机焊")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/1", this.lang, "手氩")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/2", this.lang, "机弯单R")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/3", this.lang, "机弯双R")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/4", this.lang, "手弯")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/5", this.lang, "装配")
                    }]
            }
        },
        {
            "id": "0675c360-44bd-4ef1-97b9-10af8cf4ed56",
            "labelCode": "ProcessType",
            "code": "ProcessType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56", this.lang, "工序类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/control/enumValues/0", this.lang, "人工工序")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/control/enumValues/1", this.lang, "设备工序")
                    }]
            }
        },
        {
            "id": "0cdfd411-0b55-4f32-89f7-08d0e329a966",
            "labelCode": "NumberOfDevices",
            "code": "NumberOfDevices",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0cdfd411-0b55-4f32-89f7-08d0e329a966", this.lang, "设备台数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0cdfd411-0b55-4f32-89f7-08d0e329a966/placeHolder", this.lang, ""),
            "control": {"id":"0cdfd411-0b55-4f32-89f7-08d0e329a966","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "cf93b6ed-d48f-43d7-8c35-14939c4d92da",
            "labelCode": "Classes",
            "code": "Classes",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da", this.lang, "班次"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/0", this.lang, "一班")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/1", this.lang, "两班")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/2", this.lang, "三班")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'ProcesssTimeList-ProcesssTimeCard-2140232000',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}