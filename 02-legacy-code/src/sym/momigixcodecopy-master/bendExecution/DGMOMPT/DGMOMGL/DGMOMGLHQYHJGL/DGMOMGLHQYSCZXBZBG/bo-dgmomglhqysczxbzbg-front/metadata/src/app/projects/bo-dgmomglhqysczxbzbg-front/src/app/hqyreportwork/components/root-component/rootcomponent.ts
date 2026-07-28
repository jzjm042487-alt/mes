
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
import { DispatchOrderDetailRepository } from '../../models/dispatchorderdetailrepository';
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
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelrefresh1Handler } from '../../viewmodels/handlers/rootviewmodelrefresh1handler';
import { HqyReportWorkFrmControllerService as HqyReportWorkFrmControllerService1 } from '../../services/hqyreportwork_frm_controller';
import { DispatchOrderDetailProxy } from '../../models/dispatchorderdetailproxy';
import { Modalcontainer6964hqyreportwindowRootComponent } from '../../externalcomponents/modalcontainer_6964/hqyreportwindow/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_6964' : Modalcontainer6964hqyreportwindowRootComponent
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
        { provide: Repository, useExisting: DispatchOrderDetailRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        HqyReportWorkFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'e4f05910-c147-4e1c-b70e-09f555e556c4' },
        DispatchOrderDetailProxy,
        DispatchOrderDetailRepository,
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
        { provide: FORM_ID, useValue: "309789c9-8f4d-4d1c-8243-f688f27b8296" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelrefresh1Handler, multi: true },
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
        "text": this.langService.transform("button-add", this.lang, "报工"),
        "resourceId": "button-add",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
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
            "id": "695eb319-e94d-485d-8d0a-096633d904c7",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/695eb319-e94d-485d-8d0a-096633d904c7", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/695eb319-e94d-485d-8d0a-096633d904c7/placeHolder", this.lang, ""),
            "control": {"id":"695eb319-e94d-485d-8d0a-096633d904c7","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "cedc8403-9759-49a9-b025-0feb821851ea",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cedc8403-9759-49a9-b025-0feb821851ea", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cedc8403-9759-49a9-b025-0feb821851ea/placeHolder", this.lang, ""),
            "control": {"id":"cedc8403-9759-49a9-b025-0feb821851ea","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "14b1c16e-6965-4511-bdc1-06c01bde1be3",
            "labelCode": "dispatchOrderId.dispatchOrderId",
            "code": "dispatchOrderId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14b1c16e-6965-4511-bdc1-06c01bde1be3", this.lang, "派工单ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14b1c16e-6965-4511-bdc1-06c01bde1be3/placeHolder", this.lang, ""),
            "control": {"id":"14b1c16e-6965-4511-bdc1-06c01bde1be3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3e4f7b56-5995-4ea1-a958-475ba1e8d9d4",
            "labelCode": "dispatchOrderId.dispatchOrderId_batchNo",
            "code": "batchNo",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3e4f7b56-5995-4ea1-a958-475ba1e8d9d4", this.lang, "批次号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3e4f7b56-5995-4ea1-a958-475ba1e8d9d4/placeHolder", this.lang, ""),
            "control": {"id":"3e4f7b56-5995-4ea1-a958-475ba1e8d9d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
            "labelCode": "dispatchOrderId.dispatchOrderId_projectName",
            "code": "projectName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ac8cf42c-3e94-4b91-a17c-c699d2cfc72f", this.lang, "项目名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ac8cf42c-3e94-4b91-a17c-c699d2cfc72f/placeHolder", this.lang, ""),
            "control": {"id":"ac8cf42c-3e94-4b91-a17c-c699d2cfc72f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b210b48a-8393-41ef-aba3-c58c122c2abc",
            "labelCode": "dispatchOrderId.dispatchOrderId_jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b210b48a-8393-41ef-aba3-c58c122c2abc", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b210b48a-8393-41ef-aba3-c58c122c2abc/placeHolder", this.lang, ""),
            "control": {"id":"b210b48a-8393-41ef-aba3-c58c122c2abc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e53da0be-2fe1-4801-812f-7b82d5e396b6",
            "labelCode": "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e53da0be-2fe1-4801-812f-7b82d5e396b6", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e53da0be-2fe1-4801-812f-7b82d5e396b6/placeHolder", this.lang, ""),
            "control": {"id":"e53da0be-2fe1-4801-812f-7b82d5e396b6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec",
            "labelCode": "dispatchOrderId.dispatchOrderId_partsDrawingName",
            "code": "partsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec/placeHolder", this.lang, ""),
            "control": {"id":"c7d6adb6-15ef-4b57-9d5b-dd601c45d4ec","controltype":"text","require":false,"className":""}
        },
        {
            "id": "14440eb6-764a-43c9-a88e-f18f627e3d95",
            "labelCode": "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
            "code": "componentDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14440eb6-764a-43c9-a88e-f18f627e3d95", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14440eb6-764a-43c9-a88e-f18f627e3d95/placeHolder", this.lang, ""),
            "control": {"id":"14440eb6-764a-43c9-a88e-f18f627e3d95","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cc8dbf10-ef90-40d8-8cbd-45f78b370a10",
            "labelCode": "dispatchOrderId.dispatchOrderId_componentDrawingName",
            "code": "componentDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cc8dbf10-ef90-40d8-8cbd-45f78b370a10", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cc8dbf10-ef90-40d8-8cbd-45f78b370a10/placeHolder", this.lang, ""),
            "control": {"id":"cc8dbf10-ef90-40d8-8cbd-45f78b370a10","controltype":"text","require":false,"className":""}
        },
        {
            "id": "25ae6020-5fa3-4784-add0-f30b90f72fb2",
            "labelCode": "dispatchOrderId.dispatchOrderId_processName",
            "code": "processName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/25ae6020-5fa3-4784-add0-f30b90f72fb2", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/25ae6020-5fa3-4784-add0-f30b90f72fb2/placeHolder", this.lang, ""),
            "control": {"id":"25ae6020-5fa3-4784-add0-f30b90f72fb2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d51e185c-c207-4256-b0c0-48a9cc4f724d",
            "labelCode": "dispatchOrderId.dispatchOrderId_processContent",
            "code": "processContent",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d51e185c-c207-4256-b0c0-48a9cc4f724d", this.lang, "工序内容"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d51e185c-c207-4256-b0c0-48a9cc4f724d/placeHolder", this.lang, ""),
            "control": {"id":"d51e185c-c207-4256-b0c0-48a9cc4f724d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "65e3106e-68fd-4405-953f-b23adf5410b6",
            "labelCode": "dispatchOrderId.dispatchOrderId_processNo",
            "code": "processNo",
            "name": this.langService.transform("QueryScheme/query-scheme-1/65e3106e-68fd-4405-953f-b23adf5410b6", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/65e3106e-68fd-4405-953f-b23adf5410b6/placeHolder", this.lang, ""),
            "control": {"id":"65e3106e-68fd-4405-953f-b23adf5410b6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ad5042b2-7b85-49bd-811a-71c47def5b34",
            "labelCode": "dispatchOrderId.dispatchOrderId_processSerialNumber",
            "code": "processSerialNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad5042b2-7b85-49bd-811a-71c47def5b34", this.lang, "工序序号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad5042b2-7b85-49bd-811a-71c47def5b34/placeHolder", this.lang, ""),
            "control": {"id":"ad5042b2-7b85-49bd-811a-71c47def5b34","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8f9471a6-4f31-464e-b6a9-464e55a3419f",
            "labelCode": "dispatchOrderId.dispatchOrderId_singleManHour",
            "code": "singleManHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8f9471a6-4f31-464e-b6a9-464e55a3419f", this.lang, "单件工时"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8f9471a6-4f31-464e-b6a9-464e55a3419f/placeHolder", this.lang, ""),
            "control": {"id":"8f9471a6-4f31-464e-b6a9-464e55a3419f","controltype":"number","require":false,"className":"","textAlign":"left","precision":4,"isBigNumber":false}
        },
        {
            "id": "54d56adc-3fc4-400d-b2b9-d84db4c00153",
            "labelCode": "dispatchOrderId.dispatchOrderId_quasiManHour",
            "code": "quasiManHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54d56adc-3fc4-400d-b2b9-d84db4c00153", this.lang, "准结工时"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54d56adc-3fc4-400d-b2b9-d84db4c00153/placeHolder", this.lang, ""),
            "control": {"id":"54d56adc-3fc4-400d-b2b9-d84db4c00153","controltype":"number","require":false,"className":"","textAlign":"left","precision":4,"isBigNumber":false}
        },
        {
            "id": "8aa83add-e053-42dd-9995-06d3c2e03976",
            "labelCode": "dispatchOrderId.dispatchOrderId_baseTotalManHour",
            "code": "baseTotalManHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8aa83add-e053-42dd-9995-06d3c2e03976", this.lang, "合计工时"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8aa83add-e053-42dd-9995-06d3c2e03976/placeHolder", this.lang, ""),
            "control": {"id":"8aa83add-e053-42dd-9995-06d3c2e03976","controltype":"number","require":false,"className":"","textAlign":"left","precision":4,"isBigNumber":false}
        },
        {
            "id": "383ee815-d580-420a-a4f2-92b38e918d6b",
            "labelCode": "dispatchWorkerId.dispatchWorkerId",
            "code": "dispatchWorkerId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/383ee815-d580-420a-a4f2-92b38e918d6b", this.lang, "派工人ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/383ee815-d580-420a-a4f2-92b38e918d6b/placeHolder", this.lang, ""),
            "control": {"id":"383ee815-d580-420a-a4f2-92b38e918d6b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7ac4144c-6413-46f4-8f41-c90d6768f2bb",
            "labelCode": "dispatchWorkerId.dispatchWorkerId_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ac4144c-6413-46f4-8f41-c90d6768f2bb", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ac4144c-6413-46f4-8f41-c90d6768f2bb/placeHolder", this.lang, ""),
            "control": {"id":"7ac4144c-6413-46f4-8f41-c90d6768f2bb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8da84de1-396c-46b3-ac45-7c504cc8740c",
            "labelCode": "dispatchWorkerId.dispatchWorkerId_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8da84de1-396c-46b3-ac45-7c504cc8740c", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8da84de1-396c-46b3-ac45-7c504cc8740c/placeHolder", this.lang, ""),
            "control": {"id":"8da84de1-396c-46b3-ac45-7c504cc8740c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "25b84641-1303-4ff3-ba98-6f73a230ccb6",
            "labelCode": "reporterId.reporterId",
            "code": "reporterId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/25b84641-1303-4ff3-ba98-6f73a230ccb6", this.lang, "报工人ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/25b84641-1303-4ff3-ba98-6f73a230ccb6/placeHolder", this.lang, ""),
            "control": {"id":"25b84641-1303-4ff3-ba98-6f73a230ccb6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "edfaa3a3-ceca-4b32-874a-2f76313e9760",
            "labelCode": "reporterId.reporterId_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/edfaa3a3-ceca-4b32-874a-2f76313e9760", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/edfaa3a3-ceca-4b32-874a-2f76313e9760/placeHolder", this.lang, ""),
            "control": {"id":"edfaa3a3-ceca-4b32-874a-2f76313e9760","controltype":"text","require":false,"className":""}
        },
        {
            "id": "556e1c42-9b6a-4d6d-97d7-7a294bc34484",
            "labelCode": "reporterId.reporterId_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/556e1c42-9b6a-4d6d-97d7-7a294bc34484", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/556e1c42-9b6a-4d6d-97d7-7a294bc34484/placeHolder", this.lang, ""),
            "control": {"id":"556e1c42-9b6a-4d6d-97d7-7a294bc34484","controltype":"text","require":false,"className":""}
        },
        {
            "id": "97f6a857-637c-4a4e-92c5-fb221192a0ed",
            "labelCode": "reportStatus",
            "code": "reportStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/97f6a857-637c-4a4e-92c5-fb221192a0ed", this.lang, "报工状态(0:未报工,1:已报工,2:已完工,11:暂停)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/97f6a857-637c-4a4e-92c5-fb221192a0ed/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "WBG",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/97f6a857-637c-4a4e-92c5-fb221192a0ed/control/enumValues/WBG", this.lang, "未报工")
                    },
                    {
                        "value": "YBG",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/97f6a857-637c-4a4e-92c5-fb221192a0ed/control/enumValues/YBG", this.lang, "已报工")
                    },
                    {
                        "value": "YWG",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/97f6a857-637c-4a4e-92c5-fb221192a0ed/control/enumValues/YWG", this.lang, "已完工")
                    },
                    {
                        "value": "YZT",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/97f6a857-637c-4a4e-92c5-fb221192a0ed/control/enumValues/YZT", this.lang, "已暂停")
                    }]
            }
        },
        {
            "id": "f068df98-80fa-43b8-a004-d66475fd10a2",
            "labelCode": "dispatchType",
            "code": "dispatchType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f068df98-80fa-43b8-a004-d66475fd10a2", this.lang, "派工单生产类型(1手动派工（工艺工序）,2:排料(备料工序)，3:外协，4：外委,5:焊接)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f068df98-80fa-43b8-a004-d66475fd10a2/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "SDPG",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f068df98-80fa-43b8-a004-d66475fd10a2/control/enumValues/SDPG", this.lang, "手动派工")
                    },
                    {
                        "value": "WX",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f068df98-80fa-43b8-a004-d66475fd10a2/control/enumValues/WX", this.lang, "外协")
                    },
                    {
                        "value": "WW",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f068df98-80fa-43b8-a004-d66475fd10a2/control/enumValues/WW", this.lang, "外委")
                    },
                    {
                        "value": "HJ",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f068df98-80fa-43b8-a004-d66475fd10a2/control/enumValues/HJ", this.lang, "焊接")
                    }]
            }
        },
        {
            "id": "a23ff5b1-28fa-4b0b-80a5-aed0c497e053",
            "labelCode": "dispatchDate",
            "code": "dispatchDate",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a23ff5b1-28fa-4b0b-80a5-aed0c497e053", this.lang, "派工时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a23ff5b1-28fa-4b0b-80a5-aed0c497e053/placeHolder", this.lang, ""),
            "control": {"id":"a23ff5b1-28fa-4b0b-80a5-aed0c497e053","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"dispatchDate","endFieldCode":"dispatchDate","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "29e5d6da-b669-49b4-8267-a98fc34a0614",
            "labelCode": "reportDate",
            "code": "reportDate",
            "name": this.langService.transform("QueryScheme/query-scheme-1/29e5d6da-b669-49b4-8267-a98fc34a0614", this.lang, "报工时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/29e5d6da-b669-49b4-8267-a98fc34a0614/placeHolder", this.lang, ""),
            "control": {"id":"29e5d6da-b669-49b4-8267-a98fc34a0614","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"reportDate","endFieldCode":"reportDate","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "4415e37b-a8d7-4ace-9407-24cf1e865d32",
            "labelCode": "wasteQty",
            "code": "wasteQty",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4415e37b-a8d7-4ace-9407-24cf1e865d32", this.lang, "报废数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4415e37b-a8d7-4ace-9407-24cf1e865d32/placeHolder", this.lang, ""),
            "control": {"id":"4415e37b-a8d7-4ace-9407-24cf1e865d32","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "40c10c63-9c40-4615-be2a-d8963cd42664",
            "labelCode": "processRemark",
            "code": "processRemark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/40c10c63-9c40-4615-be2a-d8963cd42664", this.lang, "工序备注"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/40c10c63-9c40-4615-be2a-d8963cd42664/placeHolder", this.lang, ""),
            "control": {"id":"40c10c63-9c40-4615-be2a-d8963cd42664","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4fd0d549-ae18-4077-be31-e55f8f3b2fa7",
            "labelCode": "planDate",
            "code": "planDate",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4fd0d549-ae18-4077-be31-e55f8f3b2fa7", this.lang, "计划日期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4fd0d549-ae18-4077-be31-e55f8f3b2fa7/placeHolder", this.lang, ""),
            "control": {"id":"4fd0d549-ae18-4077-be31-e55f8f3b2fa7","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"planDate","endFieldCode":"planDate","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "2e965305-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2e965305-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2e965305-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"2e965305-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2e965305-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2e965305-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2e965305-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"2e965305-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "2e965305-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2e965305-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2e965305-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"2e965305-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2e965305-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2e965305-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2e965305-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"2e965305-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "a02911f1-37a8-42ae-9d64-3a9cc1ea51ad",
            "labelCode": "hasDeleted",
            "code": "hasDeleted",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a02911f1-37a8-42ae-9d64-3a9cc1ea51ad", this.lang, "是否已删除"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a02911f1-37a8-42ae-9d64-3a9cc1ea51ad/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a02911f1-37a8-42ae-9d64-3a9cc1ea51ad/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a02911f1-37a8-42ae-9d64-3a9cc1ea51ad/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "716a7724-73d8-4219-bc6f-6a7146fe836a",
            "labelCode": "MomWorkshopld",
            "code": "MomWorkshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/716a7724-73d8-4219-bc6f-6a7146fe836a", this.lang, "工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/716a7724-73d8-4219-bc6f-6a7146fe836a/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "dispatchOrderDetail.momWorkshopld",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/716a7724-73d8-4219-bc6f-6a7146fe836a/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": false,
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": false
                },
                "quickSelect": {
                    "enable": false,
                    "showMore": true,
                    "showItemsCount": 10
                }
            }
        },
        {
            "id": "7295982e-3b9c-40e4-9813-22ce45f47308",
            "labelCode": "dispatchNumber",
            "code": "dispatchNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7295982e-3b9c-40e4-9813-22ce45f47308", this.lang, "派工数量(班计划数量)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7295982e-3b9c-40e4-9813-22ce45f47308/placeHolder", this.lang, ""),
            "control": {"id":"7295982e-3b9c-40e4-9813-22ce45f47308","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "8d83393f-e2af-4a5a-a759-a9ff98109a1b",
            "labelCode": "materialSpecification.materialSpecification",
            "code": "materialSpecification",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8d83393f-e2af-4a5a-a759-a9ff98109a1b", this.lang, "物料规格(来源于物料基础数据表)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8d83393f-e2af-4a5a-a759-a9ff98109a1b/placeHolder", this.lang, ""),
            "control": {"id":"8d83393f-e2af-4a5a-a759-a9ff98109a1b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "574f1226-04e5-4a2f-b347-0f690c2e2de2",
            "labelCode": "materialSpecification.materialSpecification_MomSpecification",
            "code": "MomSpecification",
            "name": this.langService.transform("QueryScheme/query-scheme-1/574f1226-04e5-4a2f-b347-0f690c2e2de2", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/574f1226-04e5-4a2f-b347-0f690c2e2de2/placeHolder", this.lang, ""),
            "control": {"id":"574f1226-04e5-4a2f-b347-0f690c2e2de2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ed66083e-7b35-46e3-a1cb-5cfba9fc2abb",
            "labelCode": "RepairQuantity",
            "code": "RepairQuantity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ed66083e-7b35-46e3-a1cb-5cfba9fc2abb", this.lang, "返修数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ed66083e-7b35-46e3-a1cb-5cfba9fc2abb/placeHolder", this.lang, ""),
            "control": {"id":"ed66083e-7b35-46e3-a1cb-5cfba9fc2abb","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "9e98aee2-c248-4cb2-a550-06a3f876b96e",
            "labelCode": "teamId.teamId",
            "code": "teamId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9e98aee2-c248-4cb2-a550-06a3f876b96e", this.lang, "班组"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9e98aee2-c248-4cb2-a550-06a3f876b96e/placeHolder", this.lang, ""),
            "control": {"id":"9e98aee2-c248-4cb2-a550-06a3f876b96e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
            "labelCode": "teamId.teamId_MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6ca7ee15-7fb7-4315-9964-0b0f524e4525", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6ca7ee15-7fb7-4315-9964-0b0f524e4525/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "dispatchOrderDetail.teamId_teamId_MomTeamName",
                "textField": "momTeamName",
                "valueField": "id",
                "idField": "id",
                "helpId": "012e4902-252b-4b36-b273-b2958b514906",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/6ca7ee15-7fb7-4315-9964-0b0f524e4525/control/help/dialogTitle", this.lang, ""),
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
            "id": "6df9a5ec-0006-48a5-b1dc-a1c90d2149ca",
            "labelCode": "teamId.teamId_MomTeamCode",
            "code": "MomTeamCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6df9a5ec-0006-48a5-b1dc-a1c90d2149ca", this.lang, "班组编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6df9a5ec-0006-48a5-b1dc-a1c90d2149ca/placeHolder", this.lang, ""),
            "control": {"id":"6df9a5ec-0006-48a5-b1dc-a1c90d2149ca","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f62853e9-7474-48bd-a897-be3798a3c5a0",
            "labelCode": "planEndDate",
            "code": "planEndDate",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f62853e9-7474-48bd-a897-be3798a3c5a0", this.lang, "计划结束时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f62853e9-7474-48bd-a897-be3798a3c5a0/placeHolder", this.lang, ""),
            "control": {"id":"f62853e9-7474-48bd-a897-be3798a3c5a0","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"planEndDate","endFieldCode":"planEndDate","className":"","returnFormat":"yyyy-MM-dd"}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "716a7724-73d8-4219-bc6f-6a7146fe836a",
            "labelCode": "MomWorkshopld",
            "code": "MomWorkshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/716a7724-73d8-4219-bc6f-6a7146fe836a", this.lang, "工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/716a7724-73d8-4219-bc6f-6a7146fe836a/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "dispatchOrderDetail.momWorkshopld",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/716a7724-73d8-4219-bc6f-6a7146fe836a/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": false,
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": false
                },
                "quickSelect": {
                    "enable": false,
                    "showMore": true,
                    "showItemsCount": 10
                }
            }
        },
        {
            "id": "6ca7ee15-7fb7-4315-9964-0b0f524e4525",
            "labelCode": "teamId.teamId_MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6ca7ee15-7fb7-4315-9964-0b0f524e4525", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6ca7ee15-7fb7-4315-9964-0b0f524e4525/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "dispatchOrderDetail.teamId_teamId_MomTeamName",
                "textField": "momTeamName",
                "valueField": "id",
                "idField": "id",
                "helpId": "012e4902-252b-4b36-b273-b2958b514906",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/6ca7ee15-7fb7-4315-9964-0b0f524e4525/control/help/dialogTitle", this.lang, ""),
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
            "id": "b210b48a-8393-41ef-aba3-c58c122c2abc",
            "labelCode": "dispatchOrderId.dispatchOrderId_jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b210b48a-8393-41ef-aba3-c58c122c2abc", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b210b48a-8393-41ef-aba3-c58c122c2abc/placeHolder", this.lang, ""),
            "control": {"id":"b210b48a-8393-41ef-aba3-c58c122c2abc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ac8cf42c-3e94-4b91-a17c-c699d2cfc72f",
            "labelCode": "dispatchOrderId.dispatchOrderId_projectName",
            "code": "projectName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ac8cf42c-3e94-4b91-a17c-c699d2cfc72f", this.lang, "项目名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ac8cf42c-3e94-4b91-a17c-c699d2cfc72f/placeHolder", this.lang, ""),
            "control": {"id":"ac8cf42c-3e94-4b91-a17c-c699d2cfc72f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e53da0be-2fe1-4801-812f-7b82d5e396b6",
            "labelCode": "dispatchOrderId.dispatchOrderId_partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e53da0be-2fe1-4801-812f-7b82d5e396b6", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e53da0be-2fe1-4801-812f-7b82d5e396b6/placeHolder", this.lang, ""),
            "control": {"id":"e53da0be-2fe1-4801-812f-7b82d5e396b6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "14440eb6-764a-43c9-a88e-f18f627e3d95",
            "labelCode": "dispatchOrderId.dispatchOrderId_componentDrawingNumber",
            "code": "componentDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14440eb6-764a-43c9-a88e-f18f627e3d95", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14440eb6-764a-43c9-a88e-f18f627e3d95/placeHolder", this.lang, ""),
            "control": {"id":"14440eb6-764a-43c9-a88e-f18f627e3d95","controltype":"text","require":false,"className":""}
        },
        {
            "id": "25ae6020-5fa3-4784-add0-f30b90f72fb2",
            "labelCode": "dispatchOrderId.dispatchOrderId_processName",
            "code": "processName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/25ae6020-5fa3-4784-add0-f30b90f72fb2", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/25ae6020-5fa3-4784-add0-f30b90f72fb2/placeHolder", this.lang, ""),
            "control": {"id":"25ae6020-5fa3-4784-add0-f30b90f72fb2","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'windowsClick',
        token: 'HqyReportWork-HqyReportWindow-3331265939',
    })
    public windowsClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}