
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
import { GCJMHQYGSGLRepository } from '../../models/gcjmhqygsglrepository';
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
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelconnectPages1Handler } from '../../viewmodels/handlers/rootviewmodelconnectpages1handler';
import { rootviewmodeldelete1Handler } from '../../viewmodels/handlers/rootviewmodeldelete1handler';
import { rootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { rootviewmodelmethod11Handler } from '../../viewmodels/handlers/rootviewmodelmethod11handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { rootviewmodelmymethod3Handler } from '../../viewmodels/handlers/rootviewmodelmymethod3handler';
import { GCJMHQYGSGLFormFrmControllerService as GCJMHQYGSGLFormFrmControllerService1 } from '../../services/gcjmhqygsglform_frm_controller';
import { GCJMHQYGSGLProxy } from '../../models/gcjmhqygsglproxy';
import { Modalcontainer9626gsglhqycardformRootComponent } from '../../externalcomponents/modalcontainer_9626/gsglhqycardform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_9626' : Modalcontainer9626gsglhqycardformRootComponent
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
        { provide: Repository, useExisting: GCJMHQYGSGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        GCJMHQYGSGLFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'cd75046e-4bdb-4ffe-8fa1-b3168d339a2e' },
        GCJMHQYGSGLProxy,
        GCJMHQYGSGLRepository,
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
        { provide: FORM_ID, useValue: "94a07642-8105-4b8c-97a2-b74d1ad422e4" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelconnectPages1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeldelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmethod11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod3Handler, multi: true },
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
        "text": this.langService.transform("button-edit", this.lang, "修改"),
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
        "id": "toolBarItem-g8yu",
        "text": this.langService.transform("toolBarItem-g8yu", this.lang, "关联页面"),
        "resourceId": "toolBarItem-g8yu",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-t00h",
        "text": this.langService.transform("toolBarItem-t00h", this.lang, "删除"),
        "resourceId": "toolBarItem-t00h",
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
        'toolBarItem-g8yu': false,
        'toolBarItem-t00h': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': true,
        'button-delete': false,
        'toolBarItem-g8yu': false,
        'toolBarItem-t00h': true,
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
                this.viewModel.rootviewmodelmymethod2(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodeldelete1(args);
                break;
            case 'toolBarItem-g8yu': 
                this.viewModel.rootviewmodelconnectPages1(args);
                break;
            case 'toolBarItem-t00h': 
                this.viewModel.RemoveRows1(args);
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
            "id": "2ab8c6bf-f945-4b27-9883-bcda8731a34f",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2ab8c6bf-f945-4b27-9883-bcda8731a34f", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2ab8c6bf-f945-4b27-9883-bcda8731a34f/placeHolder", this.lang, ""),
            "control": {"id":"2ab8c6bf-f945-4b27-9883-bcda8731a34f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e/placeHolder", this.lang, ""),
            "control": {"id":"c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "0c47304d-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "0365eccb-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0365eccb-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0365eccb-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"0365eccb-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "df5659c6-73d0-4ec0-ba54-18f6160315a0",
            "labelCode": "MomSerialNumber",
            "code": "MomSerialNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/df5659c6-73d0-4ec0-ba54-18f6160315a0", this.lang, "序号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/df5659c6-73d0-4ec0-ba54-18f6160315a0/placeHolder", this.lang, ""),
            "control": {"id":"df5659c6-73d0-4ec0-ba54-18f6160315a0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
            "labelCode": "MomCompanyCode",
            "code": "MomCompanyCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/65b2d74e-2d1d-49ac-9f18-da4cc2111e29", this.lang, "公司编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/65b2d74e-2d1d-49ac-9f18-da4cc2111e29/placeHolder", this.lang, ""),
            "control": {"id":"65b2d74e-2d1d-49ac-9f18-da4cc2111e29","controltype":"text","require":false,"className":""}
        },
        {
            "id": "778f70fd-2949-4f98-852e-53e339d5c396",
            "labelCode": "MomCompanyName",
            "code": "MomCompanyName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/778f70fd-2949-4f98-852e-53e339d5c396", this.lang, "公司名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/778f70fd-2949-4f98-852e-53e339d5c396/placeHolder", this.lang, ""),
            "control": {"id":"778f70fd-2949-4f98-852e-53e339d5c396","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5eed04c3-d7b9-46e3-82fd-d2df5d14cab0",
            "labelCode": "MomCompanyAddress",
            "code": "MomCompanyAddress",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5eed04c3-d7b9-46e3-82fd-d2df5d14cab0", this.lang, "公司地址"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5eed04c3-d7b9-46e3-82fd-d2df5d14cab0/placeHolder", this.lang, ""),
            "control": {"id":"5eed04c3-d7b9-46e3-82fd-d2df5d14cab0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f9178cd0-f42b-4851-ac0c-16a4c949ab04",
            "labelCode": "MomCompanyTel",
            "code": "MomCompanyTel",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9178cd0-f42b-4851-ac0c-16a4c949ab04", this.lang, "公司电话"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9178cd0-f42b-4851-ac0c-16a4c949ab04/placeHolder", this.lang, ""),
            "control": {"id":"f9178cd0-f42b-4851-ac0c-16a4c949ab04","controltype":"text","require":false,"className":""}
        },
        {
            "id": "09e4e668-92f8-437c-94c3-27e2b23a7c46",
            "labelCode": "MomCompanyType",
            "code": "MomCompanyType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46", this.lang, "公司类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/control/enumValues/0", this.lang, "核心公司")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/control/enumValues/1", this.lang, "外委公司")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/control/enumValues/2", this.lang, "外协公司")
                    }]
            }
        },
        {
            "id": "f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreate.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f9f5a9bf-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreate.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"f9f5a9bf-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "f9f5a9bf-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreate.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"f9f5a9bf-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f9f5a9bf-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreate.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9f5a9bf-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"f9f5a9bf-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "9c3fb4e9-8894-4109-83b5-671208422f81",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9c3fb4e9-8894-4109-83b5-671208422f81", this.lang, "备用1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9c3fb4e9-8894-4109-83b5-671208422f81/placeHolder", this.lang, ""),
            "control": {"id":"9c3fb4e9-8894-4109-83b5-671208422f81","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "65b2d74e-2d1d-49ac-9f18-da4cc2111e29",
            "labelCode": "MomCompanyCode",
            "code": "MomCompanyCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/65b2d74e-2d1d-49ac-9f18-da4cc2111e29", this.lang, "公司编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/65b2d74e-2d1d-49ac-9f18-da4cc2111e29/placeHolder", this.lang, ""),
            "control": {"id":"65b2d74e-2d1d-49ac-9f18-da4cc2111e29","controltype":"text","require":false,"className":""}
        },
        {
            "id": "778f70fd-2949-4f98-852e-53e339d5c396",
            "labelCode": "MomCompanyName",
            "code": "MomCompanyName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/778f70fd-2949-4f98-852e-53e339d5c396", this.lang, "公司名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/778f70fd-2949-4f98-852e-53e339d5c396/placeHolder", this.lang, ""),
            "control": {"id":"778f70fd-2949-4f98-852e-53e339d5c396","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'GCJMHQYGSGLForm-GSGLHqyCardForm-6597365796',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Filter1.call(this, eventArgs);
    }
}