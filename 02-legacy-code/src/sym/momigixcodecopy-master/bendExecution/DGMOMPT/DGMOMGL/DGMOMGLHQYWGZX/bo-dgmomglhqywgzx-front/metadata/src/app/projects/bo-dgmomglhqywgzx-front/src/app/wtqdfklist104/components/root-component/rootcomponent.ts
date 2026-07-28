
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
import { DGMOMGLSYMWTQDFK104Repository } from '../../models/dgmomglsymwtqdfk104repository';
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
import { rootOpenDialog1Handler } from '../../viewmodels/handlers/rootopendialog1handler';
import { rootOpenDialog2Handler } from '../../viewmodels/handlers/rootopendialog2handler';
import { rootOpenDialog3Handler } from '../../viewmodels/handlers/rootopendialog3handler';
import { rootviewmodeltoolBarItemClick31Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick31handler';
import { rootviewmodeltoolBarItemClick21Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick21handler';
import { rootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { rootMyinit1Handler } from '../../viewmodels/handlers/rootmyinit1handler';
import { WTQDFKList104FrmControllerService as WTQDFKList104FrmControllerService1 } from '../../services/wtqdfklist104_frm_controller';
import { DGMOMGLSYMWTQDFK104Proxy } from '../../models/dgmomglsymwtqdfk104proxy';
import { Modalcontainer8015wtqdfkwh104RootComponent } from '../../externalcomponents/modalcontainer_8015/wtqdfkwh104/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_8015' : Modalcontainer8015wtqdfkwh104RootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMWTQDFK104Repository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        WTQDFKList104FrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '10c3cc62-bd15-44f5-ac85-b9f27060eea4' },
        DGMOMGLSYMWTQDFK104Proxy,
        DGMOMGLSYMWTQDFK104Repository,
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
        { provide: FORM_ID, useValue: "3382a978-2379-47c2-9cc0-1650d9f75b63" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootOpenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootOpenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootOpenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick31Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootMyinit1Handler, multi: true },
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
        this.viewModel.rootMyinit1(); 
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
        "id": "button-approve",
        "text": this.langService.transform("button-approve", this.lang, "提交审批"),
        "resourceId": "button-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel-approve",
        "text": this.langService.transform("button-cancel-approve", this.lang, "取消提交审批"),
        "resourceId": "button-cancel-approve",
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
        'button-approve': !this.viewModel.stateMachine['canApprove'],
        'button-cancel-approve': !this.viewModel.stateMachine['canCancelApprove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': true,
        'button-delete': true,
        'button-approve': true,
        'button-cancel-approve': false,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootOpenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodeltoolBarItemClick21(args);
                break;
            case 'button-view': 
                this.viewModel.rootviewmodeltoolBarItemClick31(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodeltoolBarItemClick1(args);
                break;
            case 'button-approve': 
                this.viewModel.submitWithBizDefKey1(args);
                break;
            case 'button-cancel-approve': 
                this.viewModel.cancelSubmitWithDataId1(args);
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
            "id": "56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5/placeHolder", this.lang, ""),
            "control": {"id":"56cb8df6-6bdd-42b4-b1ee-f0cc1bba23d5","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5b6a1d28-9527-432b-b27c-0bc8a875f57a",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5b6a1d28-9527-432b-b27c-0bc8a875f57a", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5b6a1d28-9527-432b-b27c-0bc8a875f57a/placeHolder", this.lang, ""),
            "control": {"id":"5b6a1d28-9527-432b-b27c-0bc8a875f57a","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "待提交")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "审批中")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "已完成")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "7b8012c0-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7b8012c0-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7b8012c0-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"7b8012c0-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"ae2a9d7b-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ae2a9d7b-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"ae2a9d7b-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "ae2a9d7b-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"ae2a9d7b-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ae2a9d7b-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae2a9d7b-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"ae2a9d7b-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "7396bedf-e312-49a1-83c0-8c9b11f5f793",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7396bedf-e312-49a1-83c0-8c9b11f5f793", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7396bedf-e312-49a1-83c0-8c9b11f5f793/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7396bedf-e312-49a1-83c0-8c9b11f5f793/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7396bedf-e312-49a1-83c0-8c9b11f5f793/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "40a68c2e-d92b-47e6-b25e-df224b860bfc",
            "labelCode": "MomWorkshopId.MomWorkshopId",
            "code": "MomWorkshopId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/40a68c2e-d92b-47e6-b25e-df224b860bfc", this.lang, "车间id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/40a68c2e-d92b-47e6-b25e-df224b860bfc/placeHolder", this.lang, ""),
            "control": {"id":"40a68c2e-d92b-47e6-b25e-df224b860bfc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1b8013f1-b0fe-4e7d-9e54-ea3799de411c",
            "labelCode": "MomWorkshopId.MomWorkshopId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1b8013f1-b0fe-4e7d-9e54-ea3799de411c", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1b8013f1-b0fe-4e7d-9e54-ea3799de411c/placeHolder", this.lang, ""),
            "control": {"id":"1b8013f1-b0fe-4e7d-9e54-ea3799de411c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d80afa68-3631-4382-a949-2715061592a1",
            "labelCode": "MomWorkshopId.MomWorkshopId_MomFactoryCode",
            "code": "MomFactoryCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d80afa68-3631-4382-a949-2715061592a1", this.lang, "工厂编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d80afa68-3631-4382-a949-2715061592a1/placeHolder", this.lang, ""),
            "control": {"id":"d80afa68-3631-4382-a949-2715061592a1","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
            "labelCode": "MomWorkshopId.MomWorkshopId_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/80d5d2ce-c05a-41b9-8d98-5edfbdb01e04", this.lang, "责任部门"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/80d5d2ce-c05a-41b9-8d98-5edfbdb01e04/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLSYMWTQDFK104.momWorkshopId_MomWorkshopId_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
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
            "id": "85c31975-fd27-4db2-835a-68dc551b50ad",
            "labelCode": "MomWorkshopId.MomWorkshopId_MomFactoryShortName",
            "code": "MomFactoryShortName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/85c31975-fd27-4db2-835a-68dc551b50ad", this.lang, "工厂短名"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/85c31975-fd27-4db2-835a-68dc551b50ad/placeHolder", this.lang, ""),
            "control": {"id":"85c31975-fd27-4db2-835a-68dc551b50ad","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6a981bc7-760c-45a9-b36e-73b8b584bc6c", this.lang, "质量问题编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6a981bc7-760c-45a9-b36e-73b8b584bc6c/placeHolder", this.lang, ""),
            "control": {"id":"6a981bc7-760c-45a9-b36e-73b8b584bc6c","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "39190e99-7bf9-4eeb-897a-945355d654d7",
            "labelCode": "MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/39190e99-7bf9-4eeb-897a-945355d654d7", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/39190e99-7bf9-4eeb-897a-945355d654d7/placeHolder", this.lang, ""),
            "control": {"id":"39190e99-7bf9-4eeb-897a-945355d654d7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7036a745-600c-4d09-a592-b97fa1e5d7d7",
            "labelCode": "MomPartNumber",
            "code": "MomPartNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7036a745-600c-4d09-a592-b97fa1e5d7d7", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7036a745-600c-4d09-a592-b97fa1e5d7d7/placeHolder", this.lang, ""),
            "control": {"id":"7036a745-600c-4d09-a592-b97fa1e5d7d7","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "e8c47333-f1e9-467b-b139-1760448af1a7",
            "labelCode": "InspectionProcess",
            "code": "InspectionProcess",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e8c47333-f1e9-467b-b139-1760448af1a7", this.lang, "检查工序"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e8c47333-f1e9-467b-b139-1760448af1a7/placeHolder", this.lang, ""),
            "control": {"id":"e8c47333-f1e9-467b-b139-1760448af1a7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "53d12057-4fd6-49ff-a18a-f466a068f905",
            "labelCode": "PictureBeforeRectification.AttachmentId",
            "code": "AttachmentId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/53d12057-4fd6-49ff-a18a-f466a068f905", this.lang, "附件Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/53d12057-4fd6-49ff-a18a-f466a068f905/placeHolder", this.lang, ""),
            "control": {"id":"53d12057-4fd6-49ff-a18a-f466a068f905","controltype":"text","require":false,"className":""}
        },
        {
            "id": "53d12057-1497-4526-86f9-290aab400e0b",
            "labelCode": "PictureBeforeRectification.FileName",
            "code": "FileName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/53d12057-1497-4526-86f9-290aab400e0b", this.lang, "附件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/53d12057-1497-4526-86f9-290aab400e0b/placeHolder", this.lang, ""),
            "control": {"id":"53d12057-1497-4526-86f9-290aab400e0b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "53d12057-dd56-4cab-a54b-577a65f9eb6e",
            "labelCode": "PictureBeforeRectification.FileSize",
            "code": "FileSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/53d12057-dd56-4cab-a54b-577a65f9eb6e", this.lang, "附件大小"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/53d12057-dd56-4cab-a54b-577a65f9eb6e/placeHolder", this.lang, ""),
            "control": {"id":"53d12057-dd56-4cab-a54b-577a65f9eb6e","controltype":"number","require":false,"className":"","textAlign":"left","precision":8,"isBigNumber":false}
        },
        {
            "id": "53d12057-a1f5-4f6c-9c82-ddb10864c652",
            "labelCode": "PictureBeforeRectification.FileCreateTime",
            "code": "FileCreateTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/53d12057-a1f5-4f6c-9c82-ddb10864c652", this.lang, "附件上传时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/53d12057-a1f5-4f6c-9c82-ddb10864c652/placeHolder", this.lang, ""),
            "control": {"id":"53d12057-a1f5-4f6c-9c82-ddb10864c652","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"FileCreateTime","endFieldCode":"FileCreateTime"}
        },
        {
            "id": "30d8b174-77b8-4082-ac58-33b9ce546454",
            "labelCode": "MomChecker",
            "code": "MomChecker",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30d8b174-77b8-4082-ac58-33b9ce546454", this.lang, "检查人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30d8b174-77b8-4082-ac58-33b9ce546454/placeHolder", this.lang, ""),
            "control": {"id":"30d8b174-77b8-4082-ac58-33b9ce546454","controltype":"text","require":false,"className":""}
        },
        {
            "id": "084a6342-682c-4321-85e1-3371a6b22bd2",
            "labelCode": "MomCheckTime",
            "code": "MomCheckTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/084a6342-682c-4321-85e1-3371a6b22bd2", this.lang, "检查时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/084a6342-682c-4321-85e1-3371a6b22bd2/placeHolder", this.lang, ""),
            "control": {"id":"084a6342-682c-4321-85e1-3371a6b22bd2","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomCheckTime","endFieldCode":"MomCheckTime"}
        },
        {
            "id": "f4bfc9dc-6588-4744-90e8-61444a262a14",
            "labelCode": "MomConfirmTime",
            "code": "MomConfirmTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f4bfc9dc-6588-4744-90e8-61444a262a14", this.lang, "确认时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f4bfc9dc-6588-4744-90e8-61444a262a14/placeHolder", this.lang, ""),
            "control": {"id":"f4bfc9dc-6588-4744-90e8-61444a262a14","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomConfirmTime","endFieldCode":"MomConfirmTime"}
        },
        {
            "id": "a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99",
            "labelCode": "MomConfirmUser",
            "code": "MomConfirmUser",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99", this.lang, "确认人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99/placeHolder", this.lang, ""),
            "control": {"id":"a8f94ce7-7cd2-4d1f-ae45-fa2a18c17e99","controltype":"text","require":false,"className":""}
        },
        {
            "id": "47253ae2-4fd6-49ff-a18a-f466a068f905",
            "labelCode": "PictureAfterRectification.AttachmentId",
            "code": "AttachmentId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-4fd6-49ff-a18a-f466a068f905", this.lang, "附件Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-4fd6-49ff-a18a-f466a068f905/placeHolder", this.lang, ""),
            "control": {"id":"47253ae2-4fd6-49ff-a18a-f466a068f905","controltype":"text","require":false,"className":""}
        },
        {
            "id": "47253ae2-1497-4526-86f9-290aab400e0b",
            "labelCode": "PictureAfterRectification.FileName",
            "code": "FileName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-1497-4526-86f9-290aab400e0b", this.lang, "附件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-1497-4526-86f9-290aab400e0b/placeHolder", this.lang, ""),
            "control": {"id":"47253ae2-1497-4526-86f9-290aab400e0b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "47253ae2-dd56-4cab-a54b-577a65f9eb6e",
            "labelCode": "PictureAfterRectification.FileSize",
            "code": "FileSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-dd56-4cab-a54b-577a65f9eb6e", this.lang, "附件大小"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-dd56-4cab-a54b-577a65f9eb6e/placeHolder", this.lang, ""),
            "control": {"id":"47253ae2-dd56-4cab-a54b-577a65f9eb6e","controltype":"number","require":false,"className":"","textAlign":"left","precision":8,"isBigNumber":false}
        },
        {
            "id": "47253ae2-a1f5-4f6c-9c82-ddb10864c652",
            "labelCode": "PictureAfterRectification.FileCreateTime",
            "code": "FileCreateTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-a1f5-4f6c-9c82-ddb10864c652", this.lang, "附件上传时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/47253ae2-a1f5-4f6c-9c82-ddb10864c652/placeHolder", this.lang, ""),
            "control": {"id":"47253ae2-a1f5-4f6c-9c82-ddb10864c652","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"FileCreateTime","endFieldCode":"FileCreateTime"}
        },
        {
            "id": "43e8a57e-aee1-4327-a6b7-2b44781556cf",
            "labelCode": "ProcessingStatus",
            "code": "ProcessingStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/43e8a57e-aee1-4327-a6b7-2b44781556cf", this.lang, "处理状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/43e8a57e-aee1-4327-a6b7-2b44781556cf/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/43e8a57e-aee1-4327-a6b7-2b44781556cf/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/43e8a57e-aee1-4327-a6b7-2b44781556cf/control/enumValues/1", this.lang, "处理中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/43e8a57e-aee1-4327-a6b7-2b44781556cf/control/enumValues/2", this.lang, "已处理")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "e88eb2cf-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "待提交")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "审批中")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "已完成")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/e88eb2cf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "80d5d2ce-c05a-41b9-8d98-5edfbdb01e04",
            "labelCode": "MomWorkshopId.MomWorkshopId_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/80d5d2ce-c05a-41b9-8d98-5edfbdb01e04", this.lang, "责任部门"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/80d5d2ce-c05a-41b9-8d98-5edfbdb01e04/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLSYMWTQDFK104.momWorkshopId_MomWorkshopId_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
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
            "id": "6a981bc7-760c-45a9-b36e-73b8b584bc6c",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6a981bc7-760c-45a9-b36e-73b8b584bc6c", this.lang, "质量问题编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6a981bc7-760c-45a9-b36e-73b8b584bc6c/placeHolder", this.lang, ""),
            "control": {"id":"6a981bc7-760c-45a9-b36e-73b8b584bc6c","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "39190e99-7bf9-4eeb-897a-945355d654d7",
            "labelCode": "MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/39190e99-7bf9-4eeb-897a-945355d654d7", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/39190e99-7bf9-4eeb-897a-945355d654d7/placeHolder", this.lang, ""),
            "control": {"id":"39190e99-7bf9-4eeb-897a-945355d654d7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7036a745-600c-4d09-a592-b97fa1e5d7d7",
            "labelCode": "MomPartNumber",
            "code": "MomPartNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7036a745-600c-4d09-a592-b97fa1e5d7d7", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7036a745-600c-4d09-a592-b97fa1e5d7d7/placeHolder", this.lang, ""),
            "control": {"id":"7036a745-600c-4d09-a592-b97fa1e5d7d7","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "e8c47333-f1e9-467b-b139-1760448af1a7",
            "labelCode": "InspectionProcess",
            "code": "InspectionProcess",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e8c47333-f1e9-467b-b139-1760448af1a7", this.lang, "检查工序"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e8c47333-f1e9-467b-b139-1760448af1a7/placeHolder", this.lang, ""),
            "control": {"id":"e8c47333-f1e9-467b-b139-1760448af1a7","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'WTQDFKList104-WTQDFKWH104-4694601219',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}