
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
import { DgYjylineManagementRepository } from '../../models/dgyjylinemanagementrepository';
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
import { rootviewmodelbeforeDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbeforedelete1handler';
import { method1Handler } from '../../viewmodels/handlers/method1handler';
import { rootviewmodelzdyDeletDate1Handler } from '../../viewmodels/handlers/rootviewmodelzdydeletdate1handler';
import { DgYjylineManagementFromZFrmControllerService as DgYjylineManagementFromZFrmControllerService1 } from '../../services/dgyjylinemanagementfromz_frm_controller';
import { DgYjylineManagementProxy } from '../../models/dgyjylinemanagementproxy';
import { Modalcontainer7687dgyjylinemanagementfromtRootComponent } from '../../externalcomponents/modalcontainer_7687/dgyjylinemanagementfromt/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_7687' : Modalcontainer7687dgyjylinemanagementfromtRootComponent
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
        { provide: Repository, useExisting: DgYjylineManagementRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DgYjylineManagementFromZFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DgYjylineManagementProxy,
        DgYjylineManagementRepository,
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
        { provide: FORM_ID, useValue: "a3d99d4c-5b16-4368-98a6-801fd0379a6c" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelbeforeDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: method1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelzdyDeletDate1Handler, multi: true },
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
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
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
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "批量删除"),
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
                this.viewModel.rootviewmodelselectOpenTk1(args);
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
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "801efc5c-7cef-47ff-ac05-67dba79c6df4",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4/placeHolder", this.lang, ""),
            "control": {"id":"801efc5c-7cef-47ff-ac05-67dba79c6df4","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "13658bcf-08cf-4deb-ad4a-f22813dc91e7",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7/placeHolder", this.lang, ""),
            "control": {"id":"13658bcf-08cf-4deb-ad4a-f22813dc91e7","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"className":"","returnFormat":"yyyy-MM-dd","startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "f29e48f8-95ee-4d68-baee-a7f99be22c35",
            "labelCode": "MomLineCode",
            "code": "MomLineCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35", this.lang, "产线编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35/placeHolder", this.lang, ""),
            "control": {"id":"f29e48f8-95ee-4d68-baee-a7f99be22c35","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9f47adb9-f54c-4236-9e58-074d04073e25",
            "labelCode": "MomLineName",
            "code": "MomLineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25", this.lang, "产线名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25/placeHolder", this.lang, ""),
            "control": {"id":"9f47adb9-f54c-4236-9e58-074d04073e25","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ef01a8c8-08a5-49a3-a4c6-1a210f0f0415",
            "labelCode": "MomProductionType",
            "code": "MomProductionType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415", this.lang, "生产类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/0", this.lang, "连续生产")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/1", this.lang, "不连续生产")
                    }]
            }
        },
        {
            "id": "30b90229-55f0-4fd1-9658-e2011cdea52f",
            "labelCode": "MomWorkCenterName.MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f", this.lang, "工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f/placeHolder", this.lang, ""),
            "control": {"id":"30b90229-55f0-4fd1-9658-e2011cdea52f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c7d95c21-e38f-4b2c-ad43-ca08e837a12b",
            "labelCode": "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b", this.lang, "工作中心名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjylineManagement.momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                "textField": "momWorkCenterName",
                "valueField": "momWorkCenterName",
                "idField": "id",
                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'momWorkCenterName':'momWorkCenterName.momWorkCenterName_MomWorkCenterName','id':'momWorkCenterName.momWorkCenterName'},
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
            "id": "2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea/placeHolder", this.lang, ""),
            "control": {"id":"2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9/placeHolder", this.lang, ""),
            "control": {"id":"bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "77ada469-79ad-4275-9ecf-7c7a6d2cfbcc",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc/placeHolder", this.lang, ""),
            "control": {"id":"77ada469-79ad-4275-9ecf-7c7a6d2cfbcc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a5462137-187a-4c7d-a1fd-699963e5bfbb",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb/placeHolder", this.lang, ""),
            "control": {"id":"a5462137-187a-4c7d-a1fd-699963e5bfbb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "771445d5-1cea-4d81-99a0-7fed554ff00a",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a/placeHolder", this.lang, ""),
            "control": {"id":"771445d5-1cea-4d81-99a0-7fed554ff00a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4e16e41d-d302-4958-945d-6d8ab35293c3",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3/placeHolder", this.lang, ""),
            "control": {"id":"4e16e41d-d302-4958-945d-6d8ab35293c3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "06536e8d-5067-4fb5-b028-af58332a1dc6",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6/placeHolder", this.lang, ""),
            "control": {"id":"06536e8d-5067-4fb5-b028-af58332a1dc6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1e7a2b14-593f-441e-9daa-11982081dbe6",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6/placeHolder", this.lang, ""),
            "control": {"id":"1e7a2b14-593f-441e-9daa-11982081dbe6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7d0d4c9b-7469-44b4-89ad-34ac39187f03",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03/placeHolder", this.lang, ""),
            "control": {"id":"7d0d4c9b-7469-44b4-89ad-34ac39187f03","controltype":"text","require":false,"className":""}
        },
        {
            "id": "617061d0-dbbb-4641-927f-177c0b3f1fea",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea/placeHolder", this.lang, ""),
            "control": {"id":"617061d0-dbbb-4641-927f-177c0b3f1fea","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0409b66a-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"0409b66a-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0409b66a-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"0409b66a-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"className":"","returnFormat":"yyyy-MM-dd","startFieldCode":"MomCreateEdit.CreatedOn","endFieldCode":"MomCreateEdit.CreatedOn"}
        },
        {
            "id": "0409b66a-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"0409b66a-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0409b66a-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"0409b66a-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"className":"","returnFormat":"yyyy-MM-dd","startFieldCode":"MomCreateEdit.LastChangedOn","endFieldCode":"MomCreateEdit.LastChangedOn"}
        },
        {
            "id": "c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "ddb0a2bf-6e10-40dd-8a08-019f6d691622",
            "labelCode": "workshopCode",
            "code": "workshopCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622", this.lang, "车间编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/0", this.lang, "A102")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/1", this.lang, "A102_2")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "9f47adb9-f54c-4236-9e58-074d04073e25",
            "labelCode": "MomLineName",
            "code": "MomLineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25", this.lang, "产线名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25/placeHolder", this.lang, ""),
            "control": {"id":"9f47adb9-f54c-4236-9e58-074d04073e25","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ef01a8c8-08a5-49a3-a4c6-1a210f0f0415",
            "labelCode": "MomProductionType",
            "code": "MomProductionType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415", this.lang, "生产类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/0", this.lang, "连续生产")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/1", this.lang, "不连续生产")
                    }]
            }
        },
        {
            "id": "c7d95c21-e38f-4b2c-ad43-ca08e837a12b",
            "labelCode": "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b", this.lang, "工作中心名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjylineManagement.momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                "textField": "momWorkCenterName",
                "valueField": "momWorkCenterName",
                "idField": "id",
                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'momWorkCenterName':'momWorkCenterName.momWorkCenterName_MomWorkCenterName','id':'momWorkCenterName.momWorkCenterName'},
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
            "id": "f29e48f8-95ee-4d68-baee-a7f99be22c35",
            "labelCode": "MomLineCode",
            "code": "MomLineCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35", this.lang, "产线编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35/placeHolder", this.lang, ""),
            "control": {"id":"f29e48f8-95ee-4d68-baee-a7f99be22c35","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ddb0a2bf-6e10-40dd-8a08-019f6d691622",
            "labelCode": "workshopCode",
            "code": "workshopCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622", this.lang, "车间编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/0", this.lang, "A102")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/1", this.lang, "A102_2")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'Save',
        token: 'DgYjylineManagementFromZ-DgYjylineManagementFromT-2300744037',
    })
    public Save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}