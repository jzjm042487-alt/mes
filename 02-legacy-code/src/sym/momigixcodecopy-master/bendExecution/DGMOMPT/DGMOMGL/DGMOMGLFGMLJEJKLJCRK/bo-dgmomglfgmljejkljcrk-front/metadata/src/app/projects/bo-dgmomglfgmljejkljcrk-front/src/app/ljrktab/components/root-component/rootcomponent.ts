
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
import { DGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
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
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { LJRKTABFrmControllerService as LJRKTABFrmControllerService1 } from '../../services/ljrktab_frm_controller';
import { DGMOMLJCRKSYMProxy } from '../../models/dgmomljcrksymproxy';
import { Modalcontainer8626partinehistoryRootComponent } from '../../externalcomponents/modalcontainer_8626/partinehistory/components/root-component/rootcomponent';
import { Modalcontainer6460ljrkwhRootComponent } from '../../externalcomponents/modalcontainer_6460/ljrkwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_8626' : Modalcontainer8626partinehistoryRootComponent,
    'modalcontainer_6460' : Modalcontainer6460ljrkwhRootComponent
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
        { provide: Repository, useExisting: DGMOMLJCRKSYMRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        LJRKTABFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '69237e45-25c3-4ce3-b56b-c339997da292' },
        DGMOMLJCRKSYMProxy,
        DGMOMLJCRKSYMRepository,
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
        { provide: FORM_ID, useValue: "5d122525-8830-43b1-a57e-dae43d7953f6" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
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
        "id": "toolBarItem-oek9",
        "text": this.langService.transform("toolBarItem-oek9", this.lang, "复制"),
        "resourceId": "toolBarItem-oek9",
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
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'toolBarItem-oek9': !this.viewModel.stateMachine['canView'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'toolBarItem-oek9': true,
        'button-edit': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'toolBarItem-oek9': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod2(args);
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
            "id": "f2782adb-49f8-4835-9298-c031666fa9a6",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f2782adb-49f8-4835-9298-c031666fa9a6", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f2782adb-49f8-4835-9298-c031666fa9a6/placeHolder", this.lang, ""),
            "control": {"id":"f2782adb-49f8-4835-9298-c031666fa9a6","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "d160340d-e9ae-4d25-a0f5-95376d101358",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d160340d-e9ae-4d25-a0f5-95376d101358", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d160340d-e9ae-4d25-a0f5-95376d101358/placeHolder", this.lang, ""),
            "control": {"id":"d160340d-e9ae-4d25-a0f5-95376d101358","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "79bcc219-85ed-4848-a5f0-cf2f1a612066",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/79bcc219-85ed-4848-a5f0-cf2f1a612066", this.lang, "单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/79bcc219-85ed-4848-a5f0-cf2f1a612066/placeHolder", this.lang, ""),
            "control": {"id":"79bcc219-85ed-4848-a5f0-cf2f1a612066","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4831c705-5332-43e0-b68d-4ffedde403ef",
            "labelCode": "MomManufacturers",
            "code": "MomManufacturers",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4831c705-5332-43e0-b68d-4ffedde403ef", this.lang, "厂商"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4831c705-5332-43e0-b68d-4ffedde403ef/placeHolder", this.lang, ""),
            "control": {"id":"4831c705-5332-43e0-b68d-4ffedde403ef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2b0741a6-00f4-4bd3-8aa7-272beaeff73d", this.lang, "入库仓库id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2b0741a6-00f4-4bd3-8aa7-272beaeff73d/placeHolder", this.lang, ""),
            "control": {"id":"2b0741a6-00f4-4bd3-8aa7-272beaeff73d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5dfbfde0-055a-4e84-acde-478de18cc540",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5dfbfde0-055a-4e84-acde-478de18cc540", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5dfbfde0-055a-4e84-acde-478de18cc540/placeHolder", this.lang, ""),
            "control": {"id":"5dfbfde0-055a-4e84-acde-478de18cc540","controltype":"text","require":false,"className":""}
        },
        {
            "id": "20dfc0d5-f21a-4aed-835f-9d542a37010f",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/20dfc0d5-f21a-4aed-835f-9d542a37010f", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/20dfc0d5-f21a-4aed-835f-9d542a37010f/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'},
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
            "id": "7e49dd80-d8af-4411-bcd9-960ee22d0958",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7e49dd80-d8af-4411-bcd9-960ee22d0958", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7e49dd80-d8af-4411-bcd9-960ee22d0958/placeHolder", this.lang, ""),
            "control": {"id":"7e49dd80-d8af-4411-bcd9-960ee22d0958","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f7447ba0-3df4-4ca5-aede-06139d36f087",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f7447ba0-3df4-4ca5-aede-06139d36f087", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f7447ba0-3df4-4ca5-aede-06139d36f087/placeHolder", this.lang, ""),
            "control": {"id":"f7447ba0-3df4-4ca5-aede-06139d36f087","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0f62becd-18f5-4e6b-88c4-80e6c079f651",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0f62becd-18f5-4e6b-88c4-80e6c079f651", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0f62becd-18f5-4e6b-88c4-80e6c079f651/placeHolder", this.lang, ""),
            "control": {"id":"0f62becd-18f5-4e6b-88c4-80e6c079f651","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6bc81436-b830-4b70-bca5-5848b4dcebab",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
            "code": "ID(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6bc81436-b830-4b70-bca5-5848b4dcebab", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6bc81436-b830-4b70-bca5-5848b4dcebab/placeHolder", this.lang, ""),
            "control": {"id":"6bc81436-b830-4b70-bca5-5848b4dcebab","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ffa6252c-b2c3-46e6-b46f-2022a5bcb24c",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
            "code": "Name(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ffa6252c-b2c3-46e6-b46f-2022a5bcb24c", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ffa6252c-b2c3-46e6-b46f-2022a5bcb24c/placeHolder", this.lang, ""),
            "control": {"id":"ffa6252c-b2c3-46e6-b46f-2022a5bcb24c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "21b063c0-1fa0-41f8-8987-d82aa34dab83",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
            "code": "ID(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/21b063c0-1fa0-41f8-8987-d82aa34dab83", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/21b063c0-1fa0-41f8-8987-d82aa34dab83/placeHolder", this.lang, ""),
            "control": {"id":"21b063c0-1fa0-41f8-8987-d82aa34dab83","controltype":"text","require":false,"className":""}
        },
        {
            "id": "85e71640-20f9-487b-bff5-8a236dda868a",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
            "code": "MomFactoryName(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/85e71640-20f9-487b-bff5-8a236dda868a", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/85e71640-20f9-487b-bff5-8a236dda868a/placeHolder", this.lang, ""),
            "control": {"id":"85e71640-20f9-487b-bff5-8a236dda868a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "09fb6943-0314-45c2-88e9-ae481c546338",
            "labelCode": "MomWarehouseId.MomWarehouseId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/09fb6943-0314-45c2-88e9-ae481c546338", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/09fb6943-0314-45c2-88e9-ae481c546338/placeHolder", this.lang, ""),
            "control": {"id":"09fb6943-0314-45c2-88e9-ae481c546338","controltype":"text","require":false,"className":""}
        },
        {
            "id": "50ac7446-ec27-4569-9f90-732f0874b5eb",
            "labelCode": "MomDocumentType",
            "code": "MomDocumentType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/50ac7446-ec27-4569-9f90-732f0874b5eb", this.lang, "单据类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/50ac7446-ec27-4569-9f90-732f0874b5eb/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/50ac7446-ec27-4569-9f90-732f0874b5eb/control/enumValues/0", this.lang, "正常入库")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/50ac7446-ec27-4569-9f90-732f0874b5eb/control/enumValues/1", this.lang, "报溢入库")
                    }]
            }
        },
        {
            "id": "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/caa8c0d0-5ebc-4c32-bc73-63c44eb771a6", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/caa8c0d0-5ebc-4c32-bc73-63c44eb771a6/placeHolder", this.lang, ""),
            "control": {"id":"caa8c0d0-5ebc-4c32-bc73-63c44eb771a6","controltype":"date-time","require":false,"enableCustomFormat":true,"format":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","className":""}
        },
        {
            "id": "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
            "labelCode": "MomProductionPlan.MomProductionPlan",
            "code": "MomProductionPlan",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f8af019b-e9b6-4c2e-b590-82ffb01766ac", this.lang, "生产计划id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f8af019b-e9b6-4c2e-b590-82ffb01766ac/placeHolder", this.lang, ""),
            "control": {"id":"f8af019b-e9b6-4c2e-b590-82ffb01766ac","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/75c3e28e-11a6-410b-8e50-51f1a9c3a38f", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/75c3e28e-11a6-410b-8e50-51f1a9c3a38f/placeHolder", this.lang, ""),
            "control": {"id":"75c3e28e-11a6-410b-8e50-51f1a9c3a38f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8502c2fb-dc24-46cb-8b95-b2fb8ddfade4", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8502c2fb-dc24-46cb-8b95-b2fb8ddfade4/placeHolder", this.lang, ""),
            "control": {"id":"8502c2fb-dc24-46cb-8b95-b2fb8ddfade4","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "ed26be23-88ae-45cb-9a90-b1bdeecce699",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ed26be23-88ae-45cb-9a90-b1bdeecce699", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ed26be23-88ae-45cb-9a90-b1bdeecce699/placeHolder", this.lang, ""),
            "control": {"id":"ed26be23-88ae-45cb-9a90-b1bdeecce699","controltype":"text","require":false,"className":""}
        },
        {
            "id": "17af16a2-9c93-4125-884e-b75a30a90616",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/17af16a2-9c93-4125-884e-b75a30a90616", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/17af16a2-9c93-4125-884e-b75a30a90616/placeHolder", this.lang, ""),
            "control": {"id":"17af16a2-9c93-4125-884e-b75a30a90616","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c63014ba-0c78-47ee-a302-e3ecbd4e5721",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c63014ba-0c78-47ee-a302-e3ecbd4e5721", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c63014ba-0c78-47ee-a302-e3ecbd4e5721/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c63014ba-0c78-47ee-a302-e3ecbd4e5721/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c63014ba-0c78-47ee-a302-e3ecbd4e5721/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "f789d220-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f789d220-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f789d220-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"f789d220-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f789d220-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f789d220-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f789d220-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"f789d220-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "f789d220-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f789d220-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f789d220-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"f789d220-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f789d220-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f789d220-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f789d220-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"f789d220-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "994a291e-fe3d-4cfe-ab30-ac32525edbd9",
            "labelCode": "MomTotalNumber",
            "code": "MomTotalNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/994a291e-fe3d-4cfe-ab30-ac32525edbd9", this.lang, "库存总数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/994a291e-fe3d-4cfe-ab30-ac32525edbd9/placeHolder", this.lang, ""),
            "control": {"id":"994a291e-fe3d-4cfe-ab30-ac32525edbd9","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02eb92fd-3c28-41cf-8f0f-20483f27ec81", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02eb92fd-3c28-41cf-8f0f-20483f27ec81/placeHolder", this.lang, ""),
            "control": {"id":"02eb92fd-3c28-41cf-8f0f-20483f27ec81","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "590ecb0d-a726-4602-9e08-f87d01e7948c",
            "labelCode": "MomDocumentState",
            "code": "MomDocumentState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/590ecb0d-a726-4602-9e08-f87d01e7948c", this.lang, "单据状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/590ecb0d-a726-4602-9e08-f87d01e7948c/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/590ecb0d-a726-4602-9e08-f87d01e7948c/control/enumValues/0", this.lang, "已完成")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/590ecb0d-a726-4602-9e08-f87d01e7948c/control/enumValues/1", this.lang, "存草稿")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/590ecb0d-a726-4602-9e08-f87d01e7948c/control/enumValues/2", this.lang, "已红冲")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/590ecb0d-a726-4602-9e08-f87d01e7948c/control/enumValues/3", this.lang, "待出库")
                    }]
            }
        },
        {
            "id": "669128cb-7995-436d-81c3-71f81ed8b712",
            "labelCode": "MomPartName",
            "code": "MomPartName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/669128cb-7995-436d-81c3-71f81ed8b712", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/669128cb-7995-436d-81c3-71f81ed8b712/placeHolder", this.lang, ""),
            "control": {"id":"669128cb-7995-436d-81c3-71f81ed8b712","controltype":"text","require":false}
        },
        {
            "id": "87125d34-1995-44b5-aecb-7044841117e3",
            "labelCode": "MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/87125d34-1995-44b5-aecb-7044841117e3", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/87125d34-1995-44b5-aecb-7044841117e3/placeHolder", this.lang, ""),
            "control": {"id":"87125d34-1995-44b5-aecb-7044841117e3","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "79bcc219-85ed-4848-a5f0-cf2f1a612066",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/79bcc219-85ed-4848-a5f0-cf2f1a612066", this.lang, "单据编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/79bcc219-85ed-4848-a5f0-cf2f1a612066/placeHolder", this.lang, ""),
            "control": {"id":"79bcc219-85ed-4848-a5f0-cf2f1a612066","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4831c705-5332-43e0-b68d-4ffedde403ef",
            "labelCode": "MomManufacturers",
            "code": "MomManufacturers",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4831c705-5332-43e0-b68d-4ffedde403ef", this.lang, "厂商"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4831c705-5332-43e0-b68d-4ffedde403ef/placeHolder", this.lang, ""),
            "control": {"id":"4831c705-5332-43e0-b68d-4ffedde403ef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/75c3e28e-11a6-410b-8e50-51f1a9c3a38f", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/75c3e28e-11a6-410b-8e50-51f1a9c3a38f/placeHolder", this.lang, ""),
            "control": {"id":"75c3e28e-11a6-410b-8e50-51f1a9c3a38f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/caa8c0d0-5ebc-4c32-bc73-63c44eb771a6", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/caa8c0d0-5ebc-4c32-bc73-63c44eb771a6/placeHolder", this.lang, ""),
            "control": {"id":"caa8c0d0-5ebc-4c32-bc73-63c44eb771a6","controltype":"date-time","require":false,"enableCustomFormat":true,"format":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","className":""}
        },
        {
            "id": "20dfc0d5-f21a-4aed-835f-9d542a37010f",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/20dfc0d5-f21a-4aed-835f-9d542a37010f", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/20dfc0d5-f21a-4aed-835f-9d542a37010f/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'},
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
            "id": "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
            "labelCode": "MomPartDrawingNumber",
            "code": "MomPartDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02eb92fd-3c28-41cf-8f0f-20483f27ec81", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02eb92fd-3c28-41cf-8f0f-20483f27ec81/placeHolder", this.lang, ""),
            "control": {"id":"02eb92fd-3c28-41cf-8f0f-20483f27ec81","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "669128cb-7995-436d-81c3-71f81ed8b712",
            "labelCode": "MomPartName",
            "code": "MomPartName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/669128cb-7995-436d-81c3-71f81ed8b712", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/669128cb-7995-436d-81c3-71f81ed8b712/placeHolder", this.lang, ""),
            "control": {"id":"669128cb-7995-436d-81c3-71f81ed8b712","controltype":"text","require":false}
        },
        {
            "id": "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8502c2fb-dc24-46cb-8b95-b2fb8ddfade4", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8502c2fb-dc24-46cb-8b95-b2fb8ddfade4/placeHolder", this.lang, ""),
            "control": {"id":"8502c2fb-dc24-46cb-8b95-b2fb8ddfade4","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "87125d34-1995-44b5-aecb-7044841117e3",
            "labelCode": "MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/87125d34-1995-44b5-aecb-7044841117e3", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/87125d34-1995-44b5-aecb-7044841117e3/placeHolder", this.lang, ""),
            "control": {"id":"87125d34-1995-44b5-aecb-7044841117e3","controltype":"text","require":false}
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'LJRKTAB-LJRKWH-6456557634',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Filter1.call(this, eventArgs);
    }

    @NgSubscription({
        name: 'savecaogao',
        token: 'LJRKTAB-LJRKWH-685482335',
    })
    public savecaogao(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}