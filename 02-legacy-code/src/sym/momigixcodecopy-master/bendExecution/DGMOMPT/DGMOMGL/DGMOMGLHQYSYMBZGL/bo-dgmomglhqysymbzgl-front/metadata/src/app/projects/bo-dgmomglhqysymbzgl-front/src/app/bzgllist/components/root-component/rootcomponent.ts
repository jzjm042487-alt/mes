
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
import { DGMOMGLHQYBZGLRepository } from '../../models/dgmomglhqybzglrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { BZGLListFrmControllerService as BZGLListFrmControllerService1 } from '../../services/bzgllist_frm_controller';
import { DGMOMGLHQYBZGLProxy } from '../../models/dgmomglhqybzglproxy';
import { Modalcontainer4239dgmomglsymbzglwhformRootComponent } from '../../externalcomponents/modalcontainer_4239/dgmomglsymbzglwhform/components/root-component/rootcomponent';
import { Modalcontainer6481userconnectcardRootComponent } from '../../externalcomponents/modalcontainer_6481/userconnectcard/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_4239' : Modalcontainer4239dgmomglsymbzglwhformRootComponent,
    'modalcontainer_6481' : Modalcontainer6481userconnectcardRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYBZGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        BZGLListFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'b0606013-17d1-48a9-916b-d21980399901' },
        DGMOMGLHQYBZGLProxy,
        DGMOMGLHQYBZGLRepository,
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
        { provide: FORM_ID, useValue: "b5bf8bc1-8438-4ea6-b258-48d9975e74aa" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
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
        "id": "button-edit",
        "text": this.langService.transform("button-edit", this.lang, "编辑"),
        "resourceId": "button-edit",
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
        "id": "toolBarItem-9p8c",
        "text": this.langService.transform("toolBarItem-9p8c", this.lang, "关联用户"),
        "resourceId": "toolBarItem-9p8c",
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
        'toolBarItem-9p8c': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': true,
        'toolBarItem-9p8c': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
            case 'toolBarItem-9p8c': 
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
            "id": "d8305f3b-7d44-4d42-b42d-ce69935c424d",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d8305f3b-7d44-4d42-b42d-ce69935c424d", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d8305f3b-7d44-4d42-b42d-ce69935c424d/placeHolder", this.lang, ""),
            "control": {"id":"d8305f3b-7d44-4d42-b42d-ce69935c424d","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "fb4a02e7-ffd4-452a-92ab-d0878a619860",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fb4a02e7-ffd4-452a-92ab-d0878a619860", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fb4a02e7-ffd4-452a-92ab-d0878a619860/placeHolder", this.lang, ""),
            "control": {"id":"fb4a02e7-ffd4-452a-92ab-d0878a619860","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "59c909f3-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/59c909f3-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/59c909f3-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/59c909f3-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/59c909f3-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/59c909f3-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/59c909f3-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "dafbde90-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dafbde90-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dafbde90-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"dafbde90-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
            "labelCode": "MomTeamCode",
            "code": "MomTeamCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6faf0d8b-ee10-417b-9ba7-2db5cc0018f6", this.lang, "班组编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6faf0d8b-ee10-417b-9ba7-2db5cc0018f6/placeHolder", this.lang, ""),
            "control": {"id":"6faf0d8b-ee10-417b-9ba7-2db5cc0018f6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "64853c70-665f-42d7-ad42-1177d1f7ad8a",
            "labelCode": "MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/64853c70-665f-42d7-ad42-1177d1f7ad8a", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/64853c70-665f-42d7-ad42-1177d1f7ad8a/placeHolder", this.lang, ""),
            "control": {"id":"64853c70-665f-42d7-ad42-1177d1f7ad8a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971",
            "labelCode": "MomAffFactory",
            "code": "MomAffFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971/placeHolder", this.lang, ""),
            "control": {"id":"c5b2bcc8-e0b2-4c09-b9e0-71d1b4d8e971","controltype":"text","require":false,"className":""}
        },
        {
            "id": "def9d761-d607-4f93-a99e-820da66b2556",
            "labelCode": "MomAffWorkCenter",
            "code": "MomAffWorkCenter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/def9d761-d607-4f93-a99e-820da66b2556", this.lang, "工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/def9d761-d607-4f93-a99e-820da66b2556/placeHolder", this.lang, ""),
            "control": {"id":"def9d761-d607-4f93-a99e-820da66b2556","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "b528a45c-0311-4983-8927-6e6f21e4453d",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b528a45c-0311-4983-8927-6e6f21e4453d", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b528a45c-0311-4983-8927-6e6f21e4453d/placeHolder", this.lang, ""),
            "control": {"id":"b528a45c-0311-4983-8927-6e6f21e4453d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9e8c2602-0afd-4cdd-91ef-d810b91d785f",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9e8c2602-0afd-4cdd-91ef-d810b91d785f", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9e8c2602-0afd-4cdd-91ef-d810b91d785f/placeHolder", this.lang, ""),
            "control": {"id":"9e8c2602-0afd-4cdd-91ef-d810b91d785f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ce9ce18c-6e86-4444-a178-8873870dc86c",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ce9ce18c-6e86-4444-a178-8873870dc86c", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ce9ce18c-6e86-4444-a178-8873870dc86c/placeHolder", this.lang, ""),
            "control": {"id":"ce9ce18c-6e86-4444-a178-8873870dc86c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4d803147-3d8a-46be-a03f-0e274e48cb41",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4d803147-3d8a-46be-a03f-0e274e48cb41", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4d803147-3d8a-46be-a03f-0e274e48cb41/placeHolder", this.lang, ""),
            "control": {"id":"4d803147-3d8a-46be-a03f-0e274e48cb41","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d/placeHolder", this.lang, ""),
            "control": {"id":"a7c2bc3a-cd4f-47f6-ab4a-2d1d5e09666d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0082e0c5-3f17-4408-8e91-30b2a974c8a6",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0082e0c5-3f17-4408-8e91-30b2a974c8a6", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0082e0c5-3f17-4408-8e91-30b2a974c8a6/placeHolder", this.lang, ""),
            "control": {"id":"0082e0c5-3f17-4408-8e91-30b2a974c8a6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "efbe497c-92e6-4731-8d51-d59c46876e32",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/efbe497c-92e6-4731-8d51-d59c46876e32", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/efbe497c-92e6-4731-8d51-d59c46876e32/placeHolder", this.lang, ""),
            "control": {"id":"efbe497c-92e6-4731-8d51-d59c46876e32","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bcef7bdc-b7ae-44ef-a7eb-1f022cdec920",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bcef7bdc-b7ae-44ef-a7eb-1f022cdec920", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bcef7bdc-b7ae-44ef-a7eb-1f022cdec920/placeHolder", this.lang, ""),
            "control": {"id":"bcef7bdc-b7ae-44ef-a7eb-1f022cdec920","controltype":"text","require":false,"className":""}
        },
        {
            "id": "855c9d33-0f89-4a4f-9403-6f962caef01b",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/855c9d33-0f89-4a4f-9403-6f962caef01b", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/855c9d33-0f89-4a4f-9403-6f962caef01b/placeHolder", this.lang, ""),
            "control": {"id":"855c9d33-0f89-4a4f-9403-6f962caef01b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8229d1bc-45e8-4d8d-bfad-c85eeebb4c43",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8229d1bc-45e8-4d8d-bfad-c85eeebb4c43", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8229d1bc-45e8-4d8d-bfad-c85eeebb4c43/placeHolder", this.lang, ""),
            "control": {"id":"8229d1bc-45e8-4d8d-bfad-c85eeebb4c43","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cb87425a-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"cb87425a-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cb87425a-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"cb87425a-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "cb87425a-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"cb87425a-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cb87425a-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cb87425a-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"cb87425a-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "9622c848-46c5-4bd1-9885-ed38b6bb607d",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9622c848-46c5-4bd1-9885-ed38b6bb607d", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9622c848-46c5-4bd1-9885-ed38b6bb607d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "True",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/9622c848-46c5-4bd1-9885-ed38b6bb607d/control/enumValues/True", this.lang, "是")
                    },
                    {
                        "value": "False",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/9622c848-46c5-4bd1-9885-ed38b6bb607d/control/enumValues/False", this.lang, "否")
                    }]
            }
        },
        {
            "id": "355e1bae-381e-476f-9408-e7145a96a5fe",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/355e1bae-381e-476f-9408-e7145a96a5fe", this.lang, "数据状态(0:有效，1:无效)----"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/355e1bae-381e-476f-9408-e7145a96a5fe/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/355e1bae-381e-476f-9408-e7145a96a5fe/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/355e1bae-381e-476f-9408-e7145a96a5fe/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "1aa7f638-460d-4538-9e4a-105d261550a2",
            "labelCode": "Momremarks",
            "code": "Momremarks",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1aa7f638-460d-4538-9e4a-105d261550a2", this.lang, "备注"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1aa7f638-460d-4538-9e4a-105d261550a2/placeHolder", this.lang, ""),
            "control": {"id":"1aa7f638-460d-4538-9e4a-105d261550a2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
            "labelCode": "MomAssociatedFactory.MomAssociatedFactory",
            "code": "MomAssociatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bd7c1659-806b-42f4-bb6c-d3f44e3d271c", this.lang, "关联工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bd7c1659-806b-42f4-bb6c-d3f44e3d271c/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momAssociatedFactory",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'},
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
            "id": "9f6a5f59-6693-43e0-9ce8-64e1431676c4",
            "labelCode": "MomAssociatedFactory.MomMomAssociatedFactory_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f6a5f59-6693-43e0-9ce8-64e1431676c4", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f6a5f59-6693-43e0-9ce8-64e1431676c4/placeHolder", this.lang, ""),
            "control": {"id":"9f6a5f59-6693-43e0-9ce8-64e1431676c4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3eed0a77-ddda-4792-8d38-0a95d7e3ce91",
            "labelCode": "MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3eed0a77-ddda-4792-8d38-0a95d7e3ce91", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3eed0a77-ddda-4792-8d38-0a95d7e3ce91/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'},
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
            "id": "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
            "labelCode": "MomAssociatedWorkCenter.MomAssociatedWorkCenter",
            "code": "MomAssociatedWorkCenter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ace5331-955d-41d6-bd68-dcc1162c6e0d", this.lang, "关联工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ace5331-955d-41d6-bd68-dcc1162c6e0d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momAssociatedWorkCenter",
                "textField": "momWorkCenterName",
                "valueField": "id",
                "idField": "id",
                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'},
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
            "id": "bdffd86a-edf0-4476-b4e6-85ed8e544c5a",
            "labelCode": "MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bdffd86a-edf0-4476-b4e6-85ed8e544c5a", this.lang, "工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bdffd86a-edf0-4476-b4e6-85ed8e544c5a/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName",
                "textField": "momWorkCenterName",
                "valueField": "momWorkCenterName",
                "idField": "id",
                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'},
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
            "id": "2e0465f9-d380-4bf5-8d4f-c838957dfe6b",
            "labelCode": "MomAssociatedWorkCenter.MomAssociatedWorkCenter_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2e0465f9-d380-4bf5-8d4f-c838957dfe6b", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2e0465f9-d380-4bf5-8d4f-c838957dfe6b/placeHolder", this.lang, ""),
            "control": {"id":"2e0465f9-d380-4bf5-8d4f-c838957dfe6b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
            "labelCode": "MomProductionLine.MomProductionLine",
            "code": "MomProductionLine",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7a5730e4-ca16-47b8-a5cf-a649af4631e7", this.lang, "关联产线"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7a5730e4-ca16-47b8-a5cf-a649af4631e7/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momProductionLine",
                "textField": "momLineName",
                "valueField": "id",
                "idField": "id",
                "helpId": "813ea0ad-51b1-4980-8a65-684029888894",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'},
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
            "id": "529bc85d-e5bf-4838-8445-3515c59c3088",
            "labelCode": "MomProductionLine.MomProductionLine_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/529bc85d-e5bf-4838-8445-3515c59c3088", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/529bc85d-e5bf-4838-8445-3515c59c3088/placeHolder", this.lang, ""),
            "control": {"id":"529bc85d-e5bf-4838-8445-3515c59c3088","controltype":"text","require":false,"className":""}
        },
        {
            "id": "62d42470-df0f-4700-8fc5-6917e06ce8ec",
            "labelCode": "MomProductionLine.MomProductionLine_MomLineCode",
            "code": "MomLineCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/62d42470-df0f-4700-8fc5-6917e06ce8ec", this.lang, "产线编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/62d42470-df0f-4700-8fc5-6917e06ce8ec/placeHolder", this.lang, ""),
            "control": {"id":"62d42470-df0f-4700-8fc5-6917e06ce8ec","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e2081a7a-02c1-49cf-a48e-74d08ac9e072",
            "labelCode": "MomProductionLine.MomProductionLine_MomLineName",
            "code": "MomLineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e2081a7a-02c1-49cf-a48e-74d08ac9e072", this.lang, "产线名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e2081a7a-02c1-49cf-a48e-74d08ac9e072/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momProductionLine_MomProductionLine_MomLineName",
                "textField": "momLineName",
                "valueField": "momLineName",
                "idField": "id",
                "helpId": "813ea0ad-51b1-4980-8a65-684029888894",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'},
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
            "id": "881dc2ee-ea58-42e9-ae20-42c8d056d331",
            "labelCode": "MomProductionLine.MomProductionLine_MomProductionType",
            "code": "MomProductionType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/881dc2ee-ea58-42e9-ae20-42c8d056d331", this.lang, "生产类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/881dc2ee-ea58-42e9-ae20-42c8d056d331/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/881dc2ee-ea58-42e9-ae20-42c8d056d331/control/enumValues/0", this.lang, "连续生产")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/881dc2ee-ea58-42e9-ae20-42c8d056d331/control/enumValues/1", this.lang, "不连续生产")
                    }]
            }
        },
        {
            "id": "915ebb55-a5c5-4a87-888f-df9bf75997a5",
            "labelCode": "MomProductionLine.MomProductionLine_MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/915ebb55-a5c5-4a87-888f-df9bf75997a5", this.lang, "工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/915ebb55-a5c5-4a87-888f-df9bf75997a5/placeHolder", this.lang, ""),
            "control": {"id":"915ebb55-a5c5-4a87-888f-df9bf75997a5","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "138ef48a-efb0-4a43-91f9-15b58b644bef",
            "labelCode": "MomBy11",
            "code": "MomBy11",
            "name": this.langService.transform("QueryScheme/query-scheme-1/138ef48a-efb0-4a43-91f9-15b58b644bef", this.lang, "备用字段11（光明用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/138ef48a-efb0-4a43-91f9-15b58b644bef/placeHolder", this.lang, ""),
            "control": {"id":"138ef48a-efb0-4a43-91f9-15b58b644bef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2c205bf0-b9b7-4040-b7e1-edc469d15b9a",
            "labelCode": "MomBy12",
            "code": "MomBy12",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2c205bf0-b9b7-4040-b7e1-edc469d15b9a", this.lang, "备用字段12（光明用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2c205bf0-b9b7-4040-b7e1-edc469d15b9a/placeHolder", this.lang, ""),
            "control": {"id":"2c205bf0-b9b7-4040-b7e1-edc469d15b9a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ee18849b-9e6b-497c-b64b-d2838afe929b",
            "labelCode": "MomBy13",
            "code": "MomBy13",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ee18849b-9e6b-497c-b64b-d2838afe929b", this.lang, "备用字段13（光明用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ee18849b-9e6b-497c-b64b-d2838afe929b/placeHolder", this.lang, ""),
            "control": {"id":"ee18849b-9e6b-497c-b64b-d2838afe929b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3bf0fe85-bfae-477e-b275-7badb3582e54",
            "labelCode": "MomBy14",
            "code": "MomBy14",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3bf0fe85-bfae-477e-b275-7badb3582e54", this.lang, "备用字段14（光明用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3bf0fe85-bfae-477e-b275-7badb3582e54/placeHolder", this.lang, ""),
            "control": {"id":"3bf0fe85-bfae-477e-b275-7badb3582e54","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2e8071ed-907b-4eab-b9a1-438a5c7b1956",
            "labelCode": "MomBy15",
            "code": "MomBy15",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2e8071ed-907b-4eab-b9a1-438a5c7b1956", this.lang, "备用字段15（光明用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2e8071ed-907b-4eab-b9a1-438a5c7b1956/placeHolder", this.lang, ""),
            "control": {"id":"2e8071ed-907b-4eab-b9a1-438a5c7b1956","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "6faf0d8b-ee10-417b-9ba7-2db5cc0018f6",
            "labelCode": "MomTeamCode",
            "code": "MomTeamCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6faf0d8b-ee10-417b-9ba7-2db5cc0018f6", this.lang, "班组编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6faf0d8b-ee10-417b-9ba7-2db5cc0018f6/placeHolder", this.lang, ""),
            "control": {"id":"6faf0d8b-ee10-417b-9ba7-2db5cc0018f6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "64853c70-665f-42d7-ad42-1177d1f7ad8a",
            "labelCode": "MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/64853c70-665f-42d7-ad42-1177d1f7ad8a", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/64853c70-665f-42d7-ad42-1177d1f7ad8a/placeHolder", this.lang, ""),
            "control": {"id":"64853c70-665f-42d7-ad42-1177d1f7ad8a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bd7c1659-806b-42f4-bb6c-d3f44e3d271c",
            "labelCode": "MomAssociatedFactory.MomAssociatedFactory",
            "code": "MomAssociatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bd7c1659-806b-42f4-bb6c-d3f44e3d271c", this.lang, "关联工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bd7c1659-806b-42f4-bb6c-d3f44e3d271c/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momAssociatedFactory",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momAssociatedFactory.momAssociatedFactory','momFactoryName':'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName'},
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
            "id": "7ace5331-955d-41d6-bd68-dcc1162c6e0d",
            "labelCode": "MomAssociatedWorkCenter.MomAssociatedWorkCenter",
            "code": "MomAssociatedWorkCenter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ace5331-955d-41d6-bd68-dcc1162c6e0d", this.lang, "关联工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ace5331-955d-41d6-bd68-dcc1162c6e0d/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momAssociatedWorkCenter",
                "textField": "momWorkCenterName",
                "valueField": "id",
                "idField": "id",
                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momAssociatedWorkCenter.momAssociatedWorkCenter','momWorkCenterName':'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName'},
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
            "id": "7a5730e4-ca16-47b8-a5cf-a649af4631e7",
            "labelCode": "MomProductionLine.MomProductionLine",
            "code": "MomProductionLine",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7a5730e4-ca16-47b8-a5cf-a649af4631e7", this.lang, "关联产线"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7a5730e4-ca16-47b8-a5cf-a649af4631e7/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYBZGL.momProductionLine",
                "textField": "momLineName",
                "valueField": "id",
                "idField": "id",
                "helpId": "813ea0ad-51b1-4980-8a65-684029888894",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momProductionLine.momProductionLine','momLineName':'momProductionLine.momProductionLine_MomLineName'},
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        }]
                
                

    @NgSubscription({
        name: 'cancelclick',
        token: 'BZGLList-AboutUsersList-6679247011',
    })
    public cancelclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Filter1.call(this, eventArgs);
    }
}