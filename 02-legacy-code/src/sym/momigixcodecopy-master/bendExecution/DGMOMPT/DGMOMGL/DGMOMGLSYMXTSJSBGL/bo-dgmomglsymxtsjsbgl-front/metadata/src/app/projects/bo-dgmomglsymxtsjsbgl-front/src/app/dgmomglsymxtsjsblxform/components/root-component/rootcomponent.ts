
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
import { DGMOMGLSYMXTSJSBLXRepository } from '../../models/dgmomglsymxtsjsblxrepository';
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
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelmydelete1Handler } from '../../viewmodels/handlers/rootviewmodelmydelete1handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { DGMOMGLSYMXTSJSBLXFormFrmControllerService as DGMOMGLSYMXTSJSBLXFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsblxform_frm_controller';
import { DGMOMGLSYMXTSJSBLXProxy } from '../../models/dgmomglsymxtsjsblxproxy';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformRootComponent } from '../../externalcomponents/modalcontainer_7178/dgmomglsymxtsjsblxwhform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_7178' : Modalcontainer7178dgmomglsymxtsjsblxwhformRootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMXTSJSBLXRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLSYMXTSJSBLXFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '8d0bb890-be07-441b-8919-04997a051791' },
        DGMOMGLSYMXTSJSBLXProxy,
        DGMOMGLSYMXTSJSBLXRepository,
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
        { provide: FORM_ID, useValue: "2124556d-ae3f-4678-a459-0f9102658dda" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmydelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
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
        },{
        "id": "toolBarItem_7690",
        "text": this.langService.transform("toolBarItem_7690", this.lang, "删除"),
        "resourceId": "toolBarItem_7690",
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
        'toolBarItem_7690': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': false,
        'button-delete': false,
        'toolBarItem_7690': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
            case 'toolBarItem_7690': 
                this.viewModel.rootviewmodelmydelete1(args);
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
            "id": "bcb45137-b070-4e59-8330-998aa7a50eb8",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bcb45137-b070-4e59-8330-998aa7a50eb8", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bcb45137-b070-4e59-8330-998aa7a50eb8/placeHolder", this.lang, ""),
            "control": {"id":"bcb45137-b070-4e59-8330-998aa7a50eb8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d5456389-4750-49c3-ad8f-9c99f3e9c515",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d5456389-4750-49c3-ad8f-9c99f3e9c515", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d5456389-4750-49c3-ad8f-9c99f3e9c515/placeHolder", this.lang, ""),
            "control": {"id":"d5456389-4750-49c3-ad8f-9c99f3e9c515","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "d4519f2c-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "d951743a-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d951743a-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d951743a-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"d951743a-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "af009806-2294-416f-b49b-45a661cdbb9c",
            "labelCode": "MomCategoryCode",
            "code": "MomCategoryCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/af009806-2294-416f-b49b-45a661cdbb9c", this.lang, "类别编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/af009806-2294-416f-b49b-45a661cdbb9c/placeHolder", this.lang, ""),
            "control": {"id":"af009806-2294-416f-b49b-45a661cdbb9c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "251f255b-fe55-4a31-840a-f3a2a575ed0b",
            "labelCode": "MomCategoryName",
            "code": "MomCategoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/251f255b-fe55-4a31-840a-f3a2a575ed0b", this.lang, "类别名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/251f255b-fe55-4a31-840a-f3a2a575ed0b/placeHolder", this.lang, ""),
            "control": {"id":"251f255b-fe55-4a31-840a-f3a2a575ed0b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "460f61a4-d24c-4bd7-bce3-4d963b354283",
            "labelCode": "MomFactory",
            "code": "MomFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/460f61a4-d24c-4bd7-bce3-4d963b354283", this.lang, "工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/460f61a4-d24c-4bd7-bce3-4d963b354283/placeHolder", this.lang, ""),
            "control": {"id":"460f61a4-d24c-4bd7-bce3-4d963b354283","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9a5ac648-c2ea-45e0-ae1b-7d8391ec4b62",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9a5ac648-c2ea-45e0-ae1b-7d8391ec4b62", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9a5ac648-c2ea-45e0-ae1b-7d8391ec4b62/placeHolder", this.lang, ""),
            "control": {"id":"9a5ac648-c2ea-45e0-ae1b-7d8391ec4b62","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f7d13675-6ffc-4cba-9789-91d265add3f8",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f7d13675-6ffc-4cba-9789-91d265add3f8", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f7d13675-6ffc-4cba-9789-91d265add3f8/placeHolder", this.lang, ""),
            "control": {"id":"f7d13675-6ffc-4cba-9789-91d265add3f8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5e4cad56-6a0c-48ac-b7fe-b5a14f1bf85a",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5e4cad56-6a0c-48ac-b7fe-b5a14f1bf85a", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5e4cad56-6a0c-48ac-b7fe-b5a14f1bf85a/placeHolder", this.lang, ""),
            "control": {"id":"5e4cad56-6a0c-48ac-b7fe-b5a14f1bf85a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "027f5cec-69f4-4e16-a0ed-30a6f9f797d6",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/027f5cec-69f4-4e16-a0ed-30a6f9f797d6", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/027f5cec-69f4-4e16-a0ed-30a6f9f797d6/placeHolder", this.lang, ""),
            "control": {"id":"027f5cec-69f4-4e16-a0ed-30a6f9f797d6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ce5a83a3-4eac-4b2c-a3b9-4f807cabc326",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ce5a83a3-4eac-4b2c-a3b9-4f807cabc326", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ce5a83a3-4eac-4b2c-a3b9-4f807cabc326/placeHolder", this.lang, ""),
            "control": {"id":"ce5a83a3-4eac-4b2c-a3b9-4f807cabc326","controltype":"text","require":false,"className":""}
        },
        {
            "id": "78b0ac2c-d9f8-468d-bf0a-4daab6facac0",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/78b0ac2c-d9f8-468d-bf0a-4daab6facac0", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/78b0ac2c-d9f8-468d-bf0a-4daab6facac0/placeHolder", this.lang, ""),
            "control": {"id":"78b0ac2c-d9f8-468d-bf0a-4daab6facac0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bb86042e-bdb3-40b6-8c24-32db9f312285",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb86042e-bdb3-40b6-8c24-32db9f312285", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb86042e-bdb3-40b6-8c24-32db9f312285/placeHolder", this.lang, ""),
            "control": {"id":"bb86042e-bdb3-40b6-8c24-32db9f312285","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e4ed7b68-9847-4fdc-ae6e-c72180d9b007",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e4ed7b68-9847-4fdc-ae6e-c72180d9b007", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e4ed7b68-9847-4fdc-ae6e-c72180d9b007/placeHolder", this.lang, ""),
            "control": {"id":"e4ed7b68-9847-4fdc-ae6e-c72180d9b007","controltype":"text","require":false,"className":""}
        },
        {
            "id": "943d6d6b-39d5-4def-a068-cc45a346fc23",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/943d6d6b-39d5-4def-a068-cc45a346fc23", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/943d6d6b-39d5-4def-a068-cc45a346fc23/placeHolder", this.lang, ""),
            "control": {"id":"943d6d6b-39d5-4def-a068-cc45a346fc23","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eb7fc001-db35-42c2-8939-c9e068f895d4",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eb7fc001-db35-42c2-8939-c9e068f895d4", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eb7fc001-db35-42c2-8939-c9e068f895d4/placeHolder", this.lang, ""),
            "control": {"id":"eb7fc001-db35-42c2-8939-c9e068f895d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0008d11d-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"0008d11d-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0008d11d-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"0008d11d-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "0008d11d-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"0008d11d-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0008d11d-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0008d11d-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"0008d11d-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "839a3171-cffe-48f7-a82c-76338db3520b",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/839a3171-cffe-48f7-a82c-76338db3520b", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/839a3171-cffe-48f7-a82c-76338db3520b/placeHolder", this.lang, ""),
            "control": {"id":"839a3171-cffe-48f7-a82c-76338db3520b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "75e6f73e-92d8-4e2d-a4b2-f605b24d98b1",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/75e6f73e-92d8-4e2d-a4b2-f605b24d98b1", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/75e6f73e-92d8-4e2d-a4b2-f605b24d98b1/placeHolder", this.lang, ""),
            "control": {"id":"75e6f73e-92d8-4e2d-a4b2-f605b24d98b1","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "af009806-2294-416f-b49b-45a661cdbb9c",
            "labelCode": "MomCategoryCode",
            "code": "MomCategoryCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/af009806-2294-416f-b49b-45a661cdbb9c", this.lang, "类别编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/af009806-2294-416f-b49b-45a661cdbb9c/placeHolder", this.lang, ""),
            "control": {"id":"af009806-2294-416f-b49b-45a661cdbb9c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "251f255b-fe55-4a31-840a-f3a2a575ed0b",
            "labelCode": "MomCategoryName",
            "code": "MomCategoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/251f255b-fe55-4a31-840a-f3a2a575ed0b", this.lang, "类别名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/251f255b-fe55-4a31-840a-f3a2a575ed0b/placeHolder", this.lang, ""),
            "control": {"id":"251f255b-fe55-4a31-840a-f3a2a575ed0b","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'DGMOMGLSYMXTSJSBLXForm-DGMOMGLSYMXTSJSBLXWHForm-8119677891',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}