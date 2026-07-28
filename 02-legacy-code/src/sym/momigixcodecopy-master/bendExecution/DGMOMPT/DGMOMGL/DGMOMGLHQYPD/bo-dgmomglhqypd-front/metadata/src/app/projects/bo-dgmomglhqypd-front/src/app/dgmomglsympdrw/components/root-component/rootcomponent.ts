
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
import { DGMOMGLSYMPDRepository } from '../../models/dgmomglsympdrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { DGMOMGLSYMPDProxy } from '../../models/dgmomglsympdproxy';
import { Modalcontainer2776dgmomglsympdwhRootComponent } from '../../externalcomponents/modalcontainer_2776/dgmomglsympdwh/components/root-component/rootcomponent';
import { Modalcontainer0593dgmomglhqypdmxformRootComponent } from '../../externalcomponents/modalcontainer_0593/dgmomglhqypdmxform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_2776' : Modalcontainer2776dgmomglsympdwhRootComponent,
    'modalcontainer_0593' : Modalcontainer0593dgmomglhqypdmxformRootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMPDRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        DGMOMGLSYMPDProxy,
        DGMOMGLSYMPDRepository,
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
        { provide: FORM_ID, useValue: "6fc3f396-2a64-4e56-a7bb-d234eca2e6fb" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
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
            'button-edit': false,
            'button-view': false,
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
                this.viewModel.rootviewmodelopenDialog2(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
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
            "id": "508ea9a6-05c5-4c63-a689-228088510afd",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/508ea9a6-05c5-4c63-a689-228088510afd", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/508ea9a6-05c5-4c63-a689-228088510afd/placeHolder", this.lang, ""),
            "control": {"id":"508ea9a6-05c5-4c63-a689-228088510afd","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "9bdfd234-bc39-4c6e-9869-783246c9e04c",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9bdfd234-bc39-4c6e-9869-783246c9e04c", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9bdfd234-bc39-4c6e-9869-783246c9e04c/placeHolder", this.lang, ""),
            "control": {"id":"9bdfd234-bc39-4c6e-9869-783246c9e04c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
            "labelCode": "MomTaskCode",
            "code": "MomTaskCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4cc0690f-4220-4e25-8afd-c8cf0caa75e4", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4cc0690f-4220-4e25-8afd-c8cf0caa75e4/placeHolder", this.lang, ""),
            "control": {"id":"4cc0690f-4220-4e25-8afd-c8cf0caa75e4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fd34ae99-6fa2-4891-8111-4e4511852644",
            "labelCode": "MomWareHouseId.MomWareHouseId",
            "code": "MomWareHouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fd34ae99-6fa2-4891-8111-4e4511852644", this.lang, "盘点仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fd34ae99-6fa2-4891-8111-4e4511852644/placeHolder", this.lang, ""),
            "control": {"id":"fd34ae99-6fa2-4891-8111-4e4511852644","controltype":"text","require":false,"className":""}
        },
        {
            "id": "909666b5-be5d-4d1f-af50-26341d86708b",
            "labelCode": "MomWareHouseId.MomWareHouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/909666b5-be5d-4d1f-af50-26341d86708b", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/909666b5-be5d-4d1f-af50-26341d86708b/placeHolder", this.lang, ""),
            "control": {"id":"909666b5-be5d-4d1f-af50-26341d86708b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2f21225e-9853-42c6-8559-70fb98dea5d1",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2f21225e-9853-42c6-8559-70fb98dea5d1", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2f21225e-9853-42c6-8559-70fb98dea5d1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/2f21225e-9853-42c6-8559-70fb98dea5d1/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": false,
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                },
                "quickSelect": {
                    "enable": false,
                    "showMore": true,
                    "showItemsCount": 10
                }
            }
        },
        {
            "id": "3123c4df-9a99-4aad-aa05-080433ad816c",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3123c4df-9a99-4aad-aa05-080433ad816c", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3123c4df-9a99-4aad-aa05-080433ad816c/placeHolder", this.lang, ""),
            "control": {"id":"3123c4df-9a99-4aad-aa05-080433ad816c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2b3dc4fc-c566-43e6-b220-7e8105b0b0ad",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2b3dc4fc-c566-43e6-b220-7e8105b0b0ad", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2b3dc4fc-c566-43e6-b220-7e8105b0b0ad/placeHolder", this.lang, ""),
            "control": {"id":"2b3dc4fc-c566-43e6-b220-7e8105b0b0ad","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a3419f63-f8a2-49c4-bd93-72ad1a29b3c8",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a3419f63-f8a2-49c4-bd93-72ad1a29b3c8", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a3419f63-f8a2-49c4-bd93-72ad1a29b3c8/placeHolder", this.lang, ""),
            "control": {"id":"a3419f63-f8a2-49c4-bd93-72ad1a29b3c8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0edf9c20-63cc-4d36-96b8-712e3072e04d",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
            "code": "ID(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0edf9c20-63cc-4d36-96b8-712e3072e04d", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0edf9c20-63cc-4d36-96b8-712e3072e04d/placeHolder", this.lang, ""),
            "control": {"id":"0edf9c20-63cc-4d36-96b8-712e3072e04d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "652c738c-1d51-42ae-82a6-cd5894c2ee95",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
            "code": "Name(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/652c738c-1d51-42ae-82a6-cd5894c2ee95", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/652c738c-1d51-42ae-82a6-cd5894c2ee95/placeHolder", this.lang, ""),
            "control": {"id":"652c738c-1d51-42ae-82a6-cd5894c2ee95","controltype":"text","require":false,"className":""}
        },
        {
            "id": "de7b8d96-e731-4f07-903a-1a2a443d669b",
            "labelCode": "MomWareHouseId.MomWareHouseId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de7b8d96-e731-4f07-903a-1a2a443d669b", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de7b8d96-e731-4f07-903a-1a2a443d669b/placeHolder", this.lang, ""),
            "control": {"id":"de7b8d96-e731-4f07-903a-1a2a443d669b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "548be6bd-6cf0-4c1a-b6fa-5047af483715",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
            "code": "ID(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/548be6bd-6cf0-4c1a-b6fa-5047af483715", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/548be6bd-6cf0-4c1a-b6fa-5047af483715/placeHolder", this.lang, ""),
            "control": {"id":"548be6bd-6cf0-4c1a-b6fa-5047af483715","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ec053d8a-2ab7-44ca-85f6-2393a1af74c0",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
            "code": "MomFactoryName(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ec053d8a-2ab7-44ca-85f6-2393a1af74c0", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ec053d8a-2ab7-44ca-85f6-2393a1af74c0/placeHolder", this.lang, ""),
            "control": {"id":"ec053d8a-2ab7-44ca-85f6-2393a1af74c0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "119acb36-80be-4e57-a13c-45521a3cec4f",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId",
            "code": "MomInventoryDetailsId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/119acb36-80be-4e57-a13c-45521a3cec4f", this.lang, "库存明细id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/119acb36-80be-4e57-a13c-45521a3cec4f/placeHolder", this.lang, ""),
            "control": {"id":"119acb36-80be-4e57-a13c-45521a3cec4f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f5036bda-4213-4a18-8fc3-0b2c919bc43a",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f5036bda-4213-4a18-8fc3-0b2c919bc43a", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f5036bda-4213-4a18-8fc3-0b2c919bc43a/placeHolder", this.lang, ""),
            "control": {"id":"f5036bda-4213-4a18-8fc3-0b2c919bc43a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ed96c445-4a55-4378-ac43-d17bbd91fbad",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
            "code": "MomAvailableStock",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ed96c445-4a55-4378-ac43-d17bbd91fbad", this.lang, "可用库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ed96c445-4a55-4378-ac43-d17bbd91fbad/placeHolder", this.lang, ""),
            "control": {"id":"ed96c445-4a55-4378-ac43-d17bbd91fbad","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
            "code": "MomOutBoundQuantity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e", this.lang, "待出库数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e/placeHolder", this.lang, ""),
            "control": {"id":"55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
            "code": "MomPhysicallnventory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de", this.lang, "实物库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de/placeHolder", this.lang, ""),
            "control": {"id":"8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "7a2fd8fa-bd99-4c80-a3a0-58f95665a741",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
            "code": "MomCollectibleQuantity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7a2fd8fa-bd99-4c80-a3a0-58f95665a741", this.lang, "可领用库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7a2fd8fa-bd99-4c80-a3a0-58f95665a741/placeHolder", this.lang, ""),
            "control": {"id":"7a2fd8fa-bd99-4c80-a3a0-58f95665a741","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "f53d8d28-d89e-4954-9652-480c21c69836",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
            "code": "MomlnOrOutBoundId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f53d8d28-d89e-4954-9652-480c21c69836", this.lang, "出入库明细id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f53d8d28-d89e-4954-9652-480c21c69836/placeHolder", this.lang, ""),
            "control": {"id":"f53d8d28-d89e-4954-9652-480c21c69836","controltype":"text","require":false,"className":""}
        },
        {
            "id": "02d5d9aa-95aa-4cb3-b338-b60544881482",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02d5d9aa-95aa-4cb3-b338-b60544881482", this.lang, "仓库id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02d5d9aa-95aa-4cb3-b338-b60544881482/placeHolder", this.lang, ""),
            "control": {"id":"02d5d9aa-95aa-4cb3-b338-b60544881482","controltype":"text","require":false,"className":""}
        },
        {
            "id": "db85309a-a8c0-41a4-9c74-f49118e15be9",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
            "code": "MomReservoirAreaId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/db85309a-a8c0-41a4-9c74-f49118e15be9", this.lang, "库区id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/db85309a-a8c0-41a4-9c74-f49118e15be9/placeHolder", this.lang, ""),
            "control": {"id":"db85309a-a8c0-41a4-9c74-f49118e15be9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cd259552-ad8a-4b96-afe2-4c16499798b3",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
            "code": "MomMaterialId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cd259552-ad8a-4b96-afe2-4c16499798b3", this.lang, "物料信息id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cd259552-ad8a-4b96-afe2-4c16499798b3/placeHolder", this.lang, ""),
            "control": {"id":"cd259552-ad8a-4b96-afe2-4c16499798b3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
            "code": "MomGoodsAllocationId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5", this.lang, "货位id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5/placeHolder", this.lang, ""),
            "control": {"id":"49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63e4d47f-b27a-47df-a3fa-e1ce44df2727",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
            "code": "MomStartBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/63e4d47f-b27a-47df-a3fa-e1ce44df2727", this.lang, "开始烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/63e4d47f-b27a-47df-a3fa-e1ce44df2727/placeHolder", this.lang, ""),
            "control": {"id":"63e4d47f-b27a-47df-a3fa-e1ce44df2727","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomStartBakingTime","endFieldCode":"MomStartBakingTime"}
        },
        {
            "id": "fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
            "code": "MomEndBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5", this.lang, "完成烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5/placeHolder", this.lang, ""),
            "control": {"id":"fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomEndBakingTime","endFieldCode":"MomEndBakingTime"}
        },
        {
            "id": "494b1f58-ef97-4224-9377-18cd659b3ff1",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/494b1f58-ef97-4224-9377-18cd659b3ff1", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/494b1f58-ef97-4224-9377-18cd659b3ff1/placeHolder", this.lang, ""),
            "control": {"id":"494b1f58-ef97-4224-9377-18cd659b3ff1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9f2bad51-c171-4167-a29a-01aa4b96d00a",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "code": "MomMaterialName(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f2bad51-c171-4167-a29a-01aa4b96d00a", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f2bad51-c171-4167-a29a-01aa4b96d00a/placeHolder", this.lang, ""),
            "control": {"id":"9f2bad51-c171-4167-a29a-01aa4b96d00a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "518f0c99-86ed-4e3a-a1a3-ffe2a30d2177",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "code": "MomSpecifications(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/518f0c99-86ed-4e3a-a1a3-ffe2a30d2177", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/518f0c99-86ed-4e3a-a1a3-ffe2a30d2177/placeHolder", this.lang, ""),
            "control": {"id":"518f0c99-86ed-4e3a-a1a3-ffe2a30d2177","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b99418a6-435d-4d9b-aeee-a2293472220a",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b99418a6-435d-4d9b-aeee-a2293472220a", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b99418a6-435d-4d9b-aeee-a2293472220a/placeHolder", this.lang, ""),
            "control": {"id":"b99418a6-435d-4d9b-aeee-a2293472220a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9fe5b6e3-c83d-4575-b848-537f0afd79cd",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
            "code": "MomUnit(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9fe5b6e3-c83d-4575-b848-537f0afd79cd", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9fe5b6e3-c83d-4575-b848-537f0afd79cd/placeHolder", this.lang, ""),
            "control": {"id":"9fe5b6e3-c83d-4575-b848-537f0afd79cd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "887abb7c-ed66-402e-a4f0-c07a6bb9d7de",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
            "code": "MomPeriodValidity(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/887abb7c-ed66-402e-a4f0-c07a6bb9d7de", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/887abb7c-ed66-402e-a4f0-c07a6bb9d7de/placeHolder", this.lang, ""),
            "control": {"id":"887abb7c-ed66-402e-a4f0-c07a6bb9d7de","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomPeriodValidity(MomMaterialId)","endFieldCode":"MomPeriodValidity(MomMaterialId)"}
        },
        {
            "id": "3a730dd3-e086-4ad0-a88b-b7a10a0e939b",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName(MomWarehouseId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3a730dd3-e086-4ad0-a88b-b7a10a0e939b", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3a730dd3-e086-4ad0-a88b-b7a10a0e939b/placeHolder", this.lang, ""),
            "control": {"id":"3a730dd3-e086-4ad0-a88b-b7a10a0e939b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3517519a-8297-4530-91e4-00ad93c5d528",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
            "code": "MomWarehouseCode(MomWarehouseId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3517519a-8297-4530-91e4-00ad93c5d528", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3517519a-8297-4530-91e4-00ad93c5d528/placeHolder", this.lang, ""),
            "control": {"id":"3517519a-8297-4530-91e4-00ad93c5d528","controltype":"text","require":false,"className":""}
        },
        {
            "id": "52c3ce8f-d26a-4fd4-9e52-b7cfe704c513",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
            "code": "MomQuantity(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/52c3ce8f-d26a-4fd4-9e52-b7cfe704c513", this.lang, "数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/52c3ce8f-d26a-4fd4-9e52-b7cfe704c513/placeHolder", this.lang, ""),
            "control": {"id":"52c3ce8f-d26a-4fd4-9e52-b7cfe704c513","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "89046842-cecf-49d5-8df6-038a94a80aed",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
            "code": "MomOverdueTime(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/89046842-cecf-49d5-8df6-038a94a80aed", this.lang, "超期时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/89046842-cecf-49d5-8df6-038a94a80aed/placeHolder", this.lang, ""),
            "control": {"id":"89046842-cecf-49d5-8df6-038a94a80aed","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomOverdueTime(MomMaterialId)","endFieldCode":"MomOverdueTime(MomMaterialId)"}
        },
        {
            "id": "0dda4231-c208-44e9-a096-bd5781c64dc9",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
            "code": "MomJobNumber(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0dda4231-c208-44e9-a096-bd5781c64dc9", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0dda4231-c208-44e9-a096-bd5781c64dc9/placeHolder", this.lang, ""),
            "control": {"id":"0dda4231-c208-44e9-a096-bd5781c64dc9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c274c616-68ad-432d-96dc-dbeeb4c78470",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
            "code": "MomInspectionCode(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c274c616-68ad-432d-96dc-dbeeb4c78470", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c274c616-68ad-432d-96dc-dbeeb4c78470/placeHolder", this.lang, ""),
            "control": {"id":"c274c616-68ad-432d-96dc-dbeeb4c78470","controltype":"text","require":false,"className":""}
        },
        {
            "id": "684957fc-d5ff-4941-927e-e8d90fedbb31",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
            "code": "MomDistributionTime(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/684957fc-d5ff-4941-927e-e8d90fedbb31", this.lang, "发放时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/684957fc-d5ff-4941-927e-e8d90fedbb31/placeHolder", this.lang, ""),
            "control": {"id":"684957fc-d5ff-4941-927e-e8d90fedbb31","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDistributionTime(MomMaterialId)","endFieldCode":"MomDistributionTime(MomMaterialId)"}
        },
        {
            "id": "1834007c-4d38-407d-9ada-9292911d69a8",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
            "code": "MomInventoryUpperLimit(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1834007c-4d38-407d-9ada-9292911d69a8", this.lang, "库存上限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1834007c-4d38-407d-9ada-9292911d69a8/placeHolder", this.lang, ""),
            "control": {"id":"1834007c-4d38-407d-9ada-9292911d69a8","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "172fe4d4-30df-49df-b00f-7fbcae3bc2b5",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
            "code": "MomInventoryLowerLimit(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/172fe4d4-30df-49df-b00f-7fbcae3bc2b5", this.lang, "库存下限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/172fe4d4-30df-49df-b00f-7fbcae3bc2b5/placeHolder", this.lang, ""),
            "control": {"id":"172fe4d4-30df-49df-b00f-7fbcae3bc2b5","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "1c862c24-b4b8-4dcf-b066-64c89ca2a944",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation(MomGoodsAllocationId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1c862c24-b4b8-4dcf-b066-64c89ca2a944", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1c862c24-b4b8-4dcf-b066-64c89ca2a944/placeHolder", this.lang, ""),
            "control": {"id":"1c862c24-b4b8-4dcf-b066-64c89ca2a944","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
            "labelCode": "MomInventoryState",
            "code": "MomInventoryState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7", this.lang, "盘点状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/control/enumValues/0", this.lang, "未盘点")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/control/enumValues/1", this.lang, "盘点中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/control/enumValues/2", this.lang, "已完成")
                    }]
            }
        },
        {
            "id": "0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0f53ae17-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"0f53ae17-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "0f53ae17-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"0f53ae17-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0f53ae17-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0f53ae17-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"0f53ae17-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "6b747487-e8f2-4b41-924a-524296ae664d",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b747487-e8f2-4b41-924a-524296ae664d", this.lang, "数据状态（0：有效 1：无效）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b747487-e8f2-4b41-924a-524296ae664d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b747487-e8f2-4b41-924a-524296ae664d/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b747487-e8f2-4b41-924a-524296ae664d/control/enumValues/false", this.lang, "false")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
            "labelCode": "MomTaskCode",
            "code": "MomTaskCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4cc0690f-4220-4e25-8afd-c8cf0caa75e4", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4cc0690f-4220-4e25-8afd-c8cf0caa75e4/placeHolder", this.lang, ""),
            "control": {"id":"4cc0690f-4220-4e25-8afd-c8cf0caa75e4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2f21225e-9853-42c6-8559-70fb98dea5d1",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2f21225e-9853-42c6-8559-70fb98dea5d1", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2f21225e-9853-42c6-8559-70fb98dea5d1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/2f21225e-9853-42c6-8559-70fb98dea5d1/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": false,
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                },
                "quickSelect": {
                    "enable": false,
                    "showMore": true,
                    "showItemsCount": 10
                }
            }
        },
        {
            "id": "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
            "labelCode": "MomInventoryState",
            "code": "MomInventoryState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7", this.lang, "盘点状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/control/enumValues/0", this.lang, "未盘点")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/control/enumValues/1", this.lang, "盘点中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5ebf5621-b2d5-4dc2-829c-e409db392ba7/control/enumValues/2", this.lang, "已完成")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'DGMOMGLSYMPDRW-DGMOMGLSYMPDWH-2957832802',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }

    @NgSubscription({
        name: 'editsaveclick',
        token: 'DGMOMGLSYMPDRW-DGMOMGLSYMPDWH-2957839401',
    })
    public editsaveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}