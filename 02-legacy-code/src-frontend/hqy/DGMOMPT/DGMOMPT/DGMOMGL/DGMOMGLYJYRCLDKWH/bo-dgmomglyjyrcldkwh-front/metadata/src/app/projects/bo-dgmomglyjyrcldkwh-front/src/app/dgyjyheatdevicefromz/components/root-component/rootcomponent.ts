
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
import { DGMOMGLSYMXTSJSBTZRepository } from '../../models/dgmomglsymxtsjsbtzrepository';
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
import { submitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { cancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { DGMOMGLSYMXTSJSBTZProxy } from '../../models/dgmomglsymxtsjsbtzproxy';
import { Modalcontainer8082dgyjyheatdevicefromtRootComponent } from '../../externalcomponents/modalcontainer_8082/dgyjyheatdevicefromt/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_8082' : Modalcontainer8082dgyjyheatdevicefromtRootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'b913f0d1-9547-4221-9a7b-159f46f97188' },
        DGMOMGLSYMXTSJSBTZProxy,
        DGMOMGLSYMXTSJSBTZRepository,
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
        { provide: FORM_ID, useValue: "5f69f738-31d3-41cc-b052-0f383012d2be" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: submitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: cancelSubmitWithDataId1Handler, multi: true },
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
        'button-edit': !this.viewModel.stateMachine['canEdit'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-edit': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-edit': 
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
            "id": "0100f19d-08ea-4d62-b359-d7e5b2dbd79c",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c/placeHolder", this.lang, ""),
            "control": {"id":"0100f19d-08ea-4d62-b359-d7e5b2dbd79c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9f35b420-349d-4700-be9f-d5bfcfd2a9ee",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee/placeHolder", this.lang, ""),
            "control": {"id":"9f35b420-349d-4700-be9f-d5bfcfd2a9ee","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "6b2308bf-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "Billing",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "3f10af48-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"3f10af48-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7de89932-8422-4bb8-9e33-2be945bcab9c",
            "labelCode": "MomEquipmentNumber",
            "code": "MomEquipmentNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c", this.lang, "设备编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c/placeHolder", this.lang, ""),
            "control": {"id":"7de89932-8422-4bb8-9e33-2be945bcab9c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "14b39f0e-e55e-4e09-ac65-43d5ba81acc2",
            "labelCode": "MomEquipmentName",
            "code": "MomEquipmentName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2", this.lang, "设备名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2/placeHolder", this.lang, ""),
            "control": {"id":"14b39f0e-e55e-4e09-ac65-43d5ba81acc2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9d1e9497-e568-4e35-b414-24f7114fff3a",
            "labelCode": "MomSpecificationModel",
            "code": "MomSpecificationModel",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a", this.lang, "规格型号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a/placeHolder", this.lang, ""),
            "control": {"id":"9d1e9497-e568-4e35-b414-24f7114fff3a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be25afeb-0481-4881-9908-ce35ddb6ffcd",
            "labelCode": "MomTypeNumber",
            "code": "MomTypeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd", this.lang, "类型编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd/placeHolder", this.lang, ""),
            "control": {"id":"be25afeb-0481-4881-9908-ce35ddb6ffcd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ffc7a563-f85c-410a-917c-e40b8a636a17",
            "labelCode": "MomTypeName",
            "code": "MomTypeName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17", this.lang, "类型名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17/placeHolder", this.lang, ""),
            "control": {"id":"ffc7a563-f85c-410a-917c-e40b8a636a17","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1",
            "labelCode": "MomEquipmentPrimarySecondary",
            "code": "MomEquipmentPrimarySecondary",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1", this.lang, "设备主次"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1/placeHolder", this.lang, ""),
            "control": {"id":"4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "70db1784-d6d5-478c-9adb-af63a6be6b94",
            "labelCode": "MomFunctionLocation",
            "code": "MomFunctionLocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94", this.lang, "功能位置"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94/placeHolder", this.lang, ""),
            "control": {"id":"70db1784-d6d5-478c-9adb-af63a6be6b94","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1f2e5304-90c5-4c22-bea8-ac1e4393fd9b",
            "labelCode": "MomInstallationLocation",
            "code": "MomInstallationLocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b", this.lang, "安装地点"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b/placeHolder", this.lang, ""),
            "control": {"id":"1f2e5304-90c5-4c22-bea8-ac1e4393fd9b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "72788e6b-158e-4674-a388-0b1c091af8cc",
            "labelCode": "MomWorkshop.MomWorkshop",
            "code": "MomWorkshop",
            "name": this.langService.transform("QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc", this.lang, "所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc/placeHolder", this.lang, ""),
            "control": {"id":"72788e6b-158e-4674-a388-0b1c091af8cc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "85dc0464-53fc-4ef1-9cab-41f957de3dd4",
            "labelCode": "MomWorkshop.MomWorkshop_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4/placeHolder", this.lang, ""),
            "control": {"id":"85dc0464-53fc-4ef1-9cab-41f957de3dd4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4997c4e9-1d97-4682-adf0-2f2f3808952e",
            "labelCode": "MomWorkshop.MomWorkshop_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e/placeHolder", this.lang, ""),
            "control": {"id":"4997c4e9-1d97-4682-adf0-2f2f3808952e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "30ac565a-eb5f-4e59-940b-09749da75eb1",
            "labelCode": "MomDepartmentCharge",
            "code": "MomDepartmentCharge",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1", this.lang, "分管部门"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1/placeHolder", this.lang, ""),
            "control": {"id":"30ac565a-eb5f-4e59-940b-09749da75eb1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "89ca1621-ef76-4123-956f-1667a46c1b0d",
            "labelCode": "MomSupplier",
            "code": "MomSupplier",
            "name": this.langService.transform("QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d", this.lang, "供货商"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d/placeHolder", this.lang, ""),
            "control": {"id":"89ca1621-ef76-4123-956f-1667a46c1b0d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "85d3a2e2-c4b1-45ec-834d-628cd708a35d",
            "labelCode": "MomDateManufacture",
            "code": "MomDateManufacture",
            "name": this.langService.transform("QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d", this.lang, "生产日期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d/placeHolder", this.lang, ""),
            "control": {"id":"85d3a2e2-c4b1-45ec-834d-628cd708a35d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "575a7197-9795-4a5a-ba36-5fe6375d768e",
            "labelCode": "MomDeviceStatus",
            "code": "MomDeviceStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e", this.lang, "设备状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e/placeHolder", this.lang, ""),
            "control": {"id":"575a7197-9795-4a5a-ba36-5fe6375d768e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e763a7bf-3183-426d-8b39-b3645fb4e9bc",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc", this.lang, "数据当前操作状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc/placeHolder", this.lang, ""),
            "control": {"id":"e763a7bf-3183-426d-8b39-b3645fb4e9bc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9404453f-9075-4a13-a651-13a3b883ab30",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30/placeHolder", this.lang, ""),
            "control": {"id":"9404453f-9075-4a13-a651-13a3b883ab30","controltype":"text","require":false,"className":""}
        },
        {
            "id": "31a8e41f-27a3-445d-bcf7-bd4d7db9a426",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426/placeHolder", this.lang, ""),
            "control": {"id":"31a8e41f-27a3-445d-bcf7-bd4d7db9a426","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6d846226-96a0-4d3e-b16e-e3167a03f1bb",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb/placeHolder", this.lang, ""),
            "control": {"id":"6d846226-96a0-4d3e-b16e-e3167a03f1bb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ea092493-14cf-41c8-8779-91f8652af22c",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c/placeHolder", this.lang, ""),
            "control": {"id":"ea092493-14cf-41c8-8779-91f8652af22c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f4cbf150-d51d-49c9-b60e-0ca69a8c432b",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b/placeHolder", this.lang, ""),
            "control": {"id":"f4cbf150-d51d-49c9-b60e-0ca69a8c432b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ba68ffc2-e52f-44ed-857c-2bcf9b07139e",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e/placeHolder", this.lang, ""),
            "control": {"id":"ba68ffc2-e52f-44ed-857c-2bcf9b07139e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4/placeHolder", this.lang, ""),
            "control": {"id":"900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e3065734-e1b9-4a99-bc54-0c23ad259816",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816/placeHolder", this.lang, ""),
            "control": {"id":"e3065734-e1b9-4a99-bc54-0c23ad259816","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4aeb19b1-4c95-41e6-a54e-16d6bc2597a8",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8/placeHolder", this.lang, ""),
            "control": {"id":"4aeb19b1-4c95-41e6-a54e-16d6bc2597a8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4d58cbc7-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"4d58cbc7-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "4d58cbc7-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"4d58cbc7-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4d58cbc7-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"4d58cbc7-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "ad43240e-dc27-4d99-9425-451e194bcd3b",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b/placeHolder", this.lang, ""),
            "control": {"id":"ad43240e-dc27-4d99-9425-451e194bcd3b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "14656e75-63f1-4d69-abe4-353de08f292f",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f/placeHolder", this.lang, ""),
            "control": {"id":"14656e75-63f1-4d69-abe4-353de08f292f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3041b0d6-c4c4-41c6-b6cb-292c9f31177c",
            "labelCode": "MomOrgMy.MomOrgMy",
            "code": "MomOrgMy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c", this.lang, "所属车间组织"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c/placeHolder", this.lang, ""),
            "control": {"id":"3041b0d6-c4c4-41c6-b6cb-292c9f31177c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6ba52a56-4ae4-4244-9648-b29551880181",
            "labelCode": "MomOrgMy.MomOrgMy_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181/placeHolder", this.lang, ""),
            "control": {"id":"6ba52a56-4ae4-4244-9648-b29551880181","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0570af02-231d-47a0-b1c8-5566231aade0",
            "labelCode": "MomOrgMy.MomOrgMy_code",
            "code": "code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0/placeHolder", this.lang, ""),
            "control": {"id":"0570af02-231d-47a0-b1c8-5566231aade0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "884da61c-a7a0-4717-9ad0-597a71b7be98",
            "labelCode": "MomOrgMy.MomOrgMy_name",
            "code": "name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98/placeHolder", this.lang, ""),
            "control": {"id":"884da61c-a7a0-4717-9ad0-597a71b7be98","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c",
            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.ParentElement",
            "code": "ParentElement",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c", this.lang, "父节点字段"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c/placeHolder", this.lang, ""),
            "control": {"id":"6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6f7921ff-f606-4999-ae4a-1357b2970daa",
            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.Sequence",
            "code": "Sequence",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa", this.lang, "顺序号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa/placeHolder", this.lang, ""),
            "control": {"id":"6f7921ff-f606-4999-ae4a-1357b2970daa","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "6f7921ff-09d1-42ed-9cd0-b823d9098a5d",
            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.Layer",
            "code": "Layer",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d", this.lang, "级数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d/placeHolder", this.lang, ""),
            "control": {"id":"6f7921ff-09d1-42ed-9cd0-b823d9098a5d","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "6f7921ff-c6cd-46a5-b05f-9f25f02edf7f",
            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.IsDetail",
            "code": "IsDetail",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f", this.lang, "是否明细"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "5f8710d9-80fd-4d70-9a6f-a5866e7faf64",
            "labelCode": "MomBy11",
            "code": "MomBy11",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64", this.lang, "逻辑删除"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "af916bf7-dfe1-4a95-8c29-84fc89c8c256",
            "labelCode": "MomUpdateUser",
            "code": "MomUpdateUser",
            "name": this.langService.transform("QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256", this.lang, "设备更新人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256/placeHolder", this.lang, ""),
            "control": {"id":"af916bf7-dfe1-4a95-8c29-84fc89c8c256","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5",
            "labelCode": "Momproductionine.Momproductionine",
            "code": "Momproductionine",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5", this.lang, "关联产线管理"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5/placeHolder", this.lang, ""),
            "control": {"id":"8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7026ff8b-74f8-4378-a8b5-80f71d47d693",
            "labelCode": "Momproductionine.Momproductionine_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693/placeHolder", this.lang, ""),
            "control": {"id":"7026ff8b-74f8-4378-a8b5-80f71d47d693","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7be7cd48-eefe-4065-bfc5-fd539f20678e",
            "labelCode": "Momproductionine.Momproductionine_MomLineName",
            "code": "MomLineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e", this.lang, "产线名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e/placeHolder", this.lang, ""),
            "control": {"id":"7be7cd48-eefe-4065-bfc5-fd539f20678e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7f5a0041-8d44-4b6d-b979-3e8bbfd0e748",
            "labelCode": "MomEnableStatus",
            "code": "MomEnableStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748", this.lang, "启用状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/0", this.lang, "启用")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/1", this.lang, "禁用")
                    }]
            }
        },
        {
            "id": "fce0a42a-dd4a-46ff-96fb-72ca9c358adf",
            "labelCode": "MomEquipment",
            "code": "MomEquipment",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf", this.lang, "炉型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/0", this.lang, "正火")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/1", this.lang, "淬火")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/2", this.lang, "回火")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/3", this.lang, "退火")
                    }]
            }
        },
        {
            "id": "31218955-c75b-4091-890d-c12bcc3dcc4f",
            "labelCode": "MomEquipmentSize",
            "code": "MomEquipmentSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f", this.lang, "设备尺寸"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f/placeHolder", this.lang, ""),
            "control": {"id":"31218955-c75b-4091-890d-c12bcc3dcc4f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8c35a4e8-92e5-4ab6-8068-03fae6a373cd",
            "labelCode": "MomHeatLength",
            "code": "MomHeatLength",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd", this.lang, "热处理长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd/placeHolder", this.lang, ""),
            "control": {"id":"8c35a4e8-92e5-4ab6-8068-03fae6a373cd","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "b7979d0b-7504-46f5-8a04-629e3c4ed5a2",
            "labelCode": "MomHeatHeight",
            "code": "MomHeatHeight",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2", this.lang, "热处理高度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2/placeHolder", this.lang, ""),
            "control": {"id":"b7979d0b-7504-46f5-8a04-629e3c4ed5a2","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e",
            "labelCode": "MomHeatWidth",
            "code": "MomHeatWidth",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e", this.lang, "热处理宽度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e/placeHolder", this.lang, ""),
            "control": {"id":"9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "97ba8190-f007-4308-b9e6-c29ef0f33e46",
            "labelCode": "MomMaxiWeighing",
            "code": "MomMaxiWeighing",
            "name": this.langService.transform("QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46", this.lang, "最大可承重"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46/placeHolder", this.lang, ""),
            "control": {"id":"97ba8190-f007-4308-b9e6-c29ef0f33e46","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "7de89932-8422-4bb8-9e33-2be945bcab9c",
            "labelCode": "MomEquipmentNumber",
            "code": "MomEquipmentNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c", this.lang, "设备编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c/placeHolder", this.lang, ""),
            "control": {"id":"7de89932-8422-4bb8-9e33-2be945bcab9c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "14b39f0e-e55e-4e09-ac65-43d5ba81acc2",
            "labelCode": "MomEquipmentName",
            "code": "MomEquipmentName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2", this.lang, "设备名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2/placeHolder", this.lang, ""),
            "control": {"id":"14b39f0e-e55e-4e09-ac65-43d5ba81acc2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "31218955-c75b-4091-890d-c12bcc3dcc4f",
            "labelCode": "MomEquipmentSize",
            "code": "MomEquipmentSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f", this.lang, "设备尺寸"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f/placeHolder", this.lang, ""),
            "control": {"id":"31218955-c75b-4091-890d-c12bcc3dcc4f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fce0a42a-dd4a-46ff-96fb-72ca9c358adf",
            "labelCode": "MomEquipment",
            "code": "MomEquipment",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf", this.lang, "炉型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/0", this.lang, "正火")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/1", this.lang, "淬火")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/2", this.lang, "回火")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/3", this.lang, "退火")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'DgYjyheatDeviceFromZ-DgYjyheatDeviceFromT-4101401609',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}