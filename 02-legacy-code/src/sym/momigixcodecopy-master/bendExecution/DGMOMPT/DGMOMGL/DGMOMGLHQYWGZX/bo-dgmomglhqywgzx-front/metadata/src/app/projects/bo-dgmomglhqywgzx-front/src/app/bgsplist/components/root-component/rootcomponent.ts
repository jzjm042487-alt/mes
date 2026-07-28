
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
import { DGMOMGLSYMBDSPRepository } from '../../models/dgmomglsymbdsprepository';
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
import { rootRemoveRows1Handler } from '../../viewmodels/handlers/rootremoverows1handler';
import { DGMOMGLSYMBDSPProxy } from '../../models/dgmomglsymbdspproxy';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMBDSPRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '13b2f328-3d64-43cc-a06b-93d4053c9f3e' },
        DGMOMGLSYMBDSPProxy,
        DGMOMGLSYMBDSPRepository,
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
        { provide: FORM_ID, useValue: "84fae9ee-e9f1-47dd-9438-3ca134544656" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootRemoveRows1Handler, multi: true },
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
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'button-approve': !this.viewModel.stateMachine['canApprove'],
        'button-cancel-approve': !this.viewModel.stateMachine['canCancelApprove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-delete': true,
        'button-approve': true,
        'button-cancel-approve': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-delete': 
                this.viewModel.rootRemoveRows1(args);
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
            "id": "5e1642a5-9799-4308-b095-74630bfb50f5",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5e1642a5-9799-4308-b095-74630bfb50f5", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5e1642a5-9799-4308-b095-74630bfb50f5/placeHolder", this.lang, ""),
            "control": {"id":"5e1642a5-9799-4308-b095-74630bfb50f5","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "802efc9f-a284-454a-b65d-23e02a19111c",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/802efc9f-a284-454a-b65d-23e02a19111c", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/802efc9f-a284-454a-b65d-23e02a19111c/placeHolder", this.lang, ""),
            "control": {"id":"802efc9f-a284-454a-b65d-23e02a19111c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0", this.lang, "审批状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "54d636ba-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54d636ba-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54d636ba-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"54d636ba-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "401b1adb-4fd6-49ff-a18a-f466a068f905",
            "labelCode": "MomCreateEdit.AttachmentId",
            "code": "AttachmentId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-4fd6-49ff-a18a-f466a068f905", this.lang, "附件Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-4fd6-49ff-a18a-f466a068f905/placeHolder", this.lang, ""),
            "control": {"id":"401b1adb-4fd6-49ff-a18a-f466a068f905","controltype":"text","require":false,"className":""}
        },
        {
            "id": "401b1adb-1497-4526-86f9-290aab400e0b",
            "labelCode": "MomCreateEdit.FileName",
            "code": "FileName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-1497-4526-86f9-290aab400e0b", this.lang, "附件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-1497-4526-86f9-290aab400e0b/placeHolder", this.lang, ""),
            "control": {"id":"401b1adb-1497-4526-86f9-290aab400e0b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "401b1adb-dd56-4cab-a54b-577a65f9eb6e",
            "labelCode": "MomCreateEdit.FileSize",
            "code": "FileSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-dd56-4cab-a54b-577a65f9eb6e", this.lang, "附件大小"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-dd56-4cab-a54b-577a65f9eb6e/placeHolder", this.lang, ""),
            "control": {"id":"401b1adb-dd56-4cab-a54b-577a65f9eb6e","controltype":"number","require":false,"className":"","textAlign":"left","precision":8,"isBigNumber":false}
        },
        {
            "id": "401b1adb-a1f5-4f6c-9c82-ddb10864c652",
            "labelCode": "MomCreateEdit.FileCreateTime",
            "code": "FileCreateTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-a1f5-4f6c-9c82-ddb10864c652", this.lang, "附件上传时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/401b1adb-a1f5-4f6c-9c82-ddb10864c652/placeHolder", this.lang, ""),
            "control": {"id":"401b1adb-a1f5-4f6c-9c82-ddb10864c652","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"FileCreateTime","endFieldCode":"FileCreateTime"}
        },
        {
            "id": "192e06b0-da7f-43e9-b21a-e619a652c194",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
            "labelCode": "MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae54ca2e-6b53-4829-9471-2fbd72b6f5f0", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae54ca2e-6b53-4829-9471-2fbd72b6f5f0/placeHolder", this.lang, ""),
            "control": {"id":"ae54ca2e-6b53-4829-9471-2fbd72b6f5f0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bd818e52-6a32-41fa-b795-512efc8a61f0",
            "labelCode": "MomPartNumber",
            "code": "MomPartNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bd818e52-6a32-41fa-b795-512efc8a61f0", this.lang, "部件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bd818e52-6a32-41fa-b795-512efc8a61f0/placeHolder", this.lang, ""),
            "control": {"id":"bd818e52-6a32-41fa-b795-512efc8a61f0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
            "labelCode": "MomComponentNum",
            "code": "MomComponentNum",
            "name": this.langService.transform("QueryScheme/query-scheme-1/284f8835-4e0b-4d69-8a4e-3a252cff15a4", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/284f8835-4e0b-4d69-8a4e-3a252cff15a4/placeHolder", this.lang, ""),
            "control": {"id":"284f8835-4e0b-4d69-8a4e-3a252cff15a4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35deaaef-05a5-4d65-9797-b63e6209ecd3",
            "labelCode": "MomProcessNumber",
            "code": "MomProcessNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35deaaef-05a5-4d65-9797-b63e6209ecd3", this.lang, "工序序号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35deaaef-05a5-4d65-9797-b63e6209ecd3/placeHolder", this.lang, ""),
            "control": {"id":"35deaaef-05a5-4d65-9797-b63e6209ecd3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "95d2af71-4242-4ee7-9192-224d060b1c3f",
            "labelCode": "MomChecker",
            "code": "MomChecker",
            "name": this.langService.transform("QueryScheme/query-scheme-1/95d2af71-4242-4ee7-9192-224d060b1c3f", this.lang, "检查人员"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/95d2af71-4242-4ee7-9192-224d060b1c3f/placeHolder", this.lang, ""),
            "control": {"id":"95d2af71-4242-4ee7-9192-224d060b1c3f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a76bf455-31ee-4a05-ab4b-aea255b2dcd2",
            "labelCode": "MomCheckTime",
            "code": "MomCheckTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a76bf455-31ee-4a05-ab4b-aea255b2dcd2", this.lang, "检查时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a76bf455-31ee-4a05-ab4b-aea255b2dcd2/placeHolder", this.lang, ""),
            "control": {"id":"a76bf455-31ee-4a05-ab4b-aea255b2dcd2","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomCheckTime","endFieldCode":"MomCheckTime"}
        },
        {
            "id": "43437af2-c81d-43a6-85af-cb3835a949cc",
            "labelCode": "MomFormName",
            "code": "MomFormName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/43437af2-c81d-43a6-85af-cb3835a949cc", this.lang, "表单名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/43437af2-c81d-43a6-85af-cb3835a949cc/placeHolder", this.lang, ""),
            "control": {"id":"43437af2-c81d-43a6-85af-cb3835a949cc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4cf88a00-d00a-445d-89b0-5ce0ff83dab3",
            "labelCode": "MomConfirmBy",
            "code": "MomConfirmBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4cf88a00-d00a-445d-89b0-5ce0ff83dab3", this.lang, "确认人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4cf88a00-d00a-445d-89b0-5ce0ff83dab3/placeHolder", this.lang, ""),
            "control": {"id":"4cf88a00-d00a-445d-89b0-5ce0ff83dab3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6df6a297-1d29-41c1-8fe6-e63e6077ddad",
            "labelCode": "MomConfirmTime",
            "code": "MomConfirmTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6df6a297-1d29-41c1-8fe6-e63e6077ddad", this.lang, "确认时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6df6a297-1d29-41c1-8fe6-e63e6077ddad/placeHolder", this.lang, ""),
            "control": {"id":"6df6a297-1d29-41c1-8fe6-e63e6077ddad","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomConfirmTime","endFieldCode":"MomConfirmTime"}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "ae54ca2e-6b53-4829-9471-2fbd72b6f5f0",
            "labelCode": "MomJobNumber",
            "code": "MomJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ae54ca2e-6b53-4829-9471-2fbd72b6f5f0", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ae54ca2e-6b53-4829-9471-2fbd72b6f5f0/placeHolder", this.lang, ""),
            "control": {"id":"ae54ca2e-6b53-4829-9471-2fbd72b6f5f0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bd818e52-6a32-41fa-b795-512efc8a61f0",
            "labelCode": "MomPartNumber",
            "code": "MomPartNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bd818e52-6a32-41fa-b795-512efc8a61f0", this.lang, "部件号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bd818e52-6a32-41fa-b795-512efc8a61f0/placeHolder", this.lang, ""),
            "control": {"id":"bd818e52-6a32-41fa-b795-512efc8a61f0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "284f8835-4e0b-4d69-8a4e-3a252cff15a4",
            "labelCode": "MomComponentNum",
            "code": "MomComponentNum",
            "name": this.langService.transform("QueryScheme/query-scheme-1/284f8835-4e0b-4d69-8a4e-3a252cff15a4", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/284f8835-4e0b-4d69-8a4e-3a252cff15a4/placeHolder", this.lang, ""),
            "control": {"id":"284f8835-4e0b-4d69-8a4e-3a252cff15a4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "43437af2-c81d-43a6-85af-cb3835a949cc",
            "labelCode": "MomFormName",
            "code": "MomFormName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/43437af2-c81d-43a6-85af-cb3835a949cc", this.lang, "表单名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/43437af2-c81d-43a6-85af-cb3835a949cc/placeHolder", this.lang, ""),
            "control": {"id":"43437af2-c81d-43a6-85af-cb3835a949cc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "493ecd1a-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0", this.lang, "审批状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        }]
                
                
}