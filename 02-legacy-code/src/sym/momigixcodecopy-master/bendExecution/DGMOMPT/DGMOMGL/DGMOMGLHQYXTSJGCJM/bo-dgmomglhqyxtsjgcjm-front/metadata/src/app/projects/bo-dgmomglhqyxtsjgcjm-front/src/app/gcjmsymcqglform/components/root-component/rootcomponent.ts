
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
import { GCJMSYMCQGLRepository } from '../../models/gcjmsymcqglrepository';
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
import { rootviewmodeldelete1Handler } from '../../viewmodels/handlers/rootviewmodeldelete1handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { GCJMSYMCQGLFormFrmControllerService as GCJMSYMCQGLFormFrmControllerService1 } from '../../services/gcjmsymcqglform_frm_controller';
import { GCJMSYMCQGLProxy } from '../../models/gcjmsymcqglproxy';
import { Modalcontainer7657gcjmsymcqglwhformRootComponent } from '../../externalcomponents/modalcontainer_7657/gcjmsymcqglwhform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_7657' : Modalcontainer7657gcjmsymcqglwhformRootComponent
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
        { provide: Repository, useExisting: GCJMSYMCQGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        GCJMSYMCQGLFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'd5225b20-454f-49e8-bfcc-5a5d6145e047' },
        GCJMSYMCQGLProxy,
        GCJMSYMCQGLRepository,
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
        { provide: FORM_ID, useValue: "07d9e9f1-b4b3-4c59-8de5-529bacd73b29" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeldelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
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
        "id": "toolBarItem-fbnl",
        "text": this.langService.transform("toolBarItem-fbnl", this.lang, "删除"),
        "resourceId": "toolBarItem-fbnl",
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
        'toolBarItem-fbnl': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': false,
        'button-delete': false,
        'toolBarItem-fbnl': true,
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
                this.viewModel.rootviewmodeldelete1(args);
                break;
            case 'toolBarItem-fbnl': 
                this.viewModel.rootviewmodelRemoveRows1(args);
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
            "id": "7c34639b-78f9-4659-872c-db68d69f7075",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7c34639b-78f9-4659-872c-db68d69f7075", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7c34639b-78f9-4659-872c-db68d69f7075/placeHolder", this.lang, ""),
            "control": {"id":"7c34639b-78f9-4659-872c-db68d69f7075","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "4609740d-b102-4afb-9659-1fee8ff5deaf",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4609740d-b102-4afb-9659-1fee8ff5deaf", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4609740d-b102-4afb-9659-1fee8ff5deaf/placeHolder", this.lang, ""),
            "control": {"id":"4609740d-b102-4afb-9659-1fee8ff5deaf","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "88f4fbe5-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "3d83f839-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3d83f839-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3d83f839-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"3d83f839-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b19615ad-7599-4b05-b470-a9e119fd783c",
            "labelCode": "MomPlantCode",
            "code": "MomPlantCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b19615ad-7599-4b05-b470-a9e119fd783c", this.lang, "厂区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b19615ad-7599-4b05-b470-a9e119fd783c/placeHolder", this.lang, ""),
            "control": {"id":"b19615ad-7599-4b05-b470-a9e119fd783c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "81bf94ae-f56d-44ed-af06-3b46c4ae9773",
            "labelCode": "MomPlantName",
            "code": "MomPlantName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/81bf94ae-f56d-44ed-af06-3b46c4ae9773", this.lang, "厂区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/81bf94ae-f56d-44ed-af06-3b46c4ae9773/placeHolder", this.lang, ""),
            "control": {"id":"81bf94ae-f56d-44ed-af06-3b46c4ae9773","controltype":"text","require":false,"className":""}
        },
        {
            "id": "487865c3-107f-40f0-9177-4c4512d043de",
            "labelCode": "MomPlantType",
            "code": "MomPlantType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/487865c3-107f-40f0-9177-4c4512d043de", this.lang, "厂区类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/487865c3-107f-40f0-9177-4c4512d043de/placeHolder", this.lang, ""),
            "control": {"id":"487865c3-107f-40f0-9177-4c4512d043de","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc",
            "labelCode": "MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "GCJMSYMCQGL.momAffiliatedFactory",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc/control/help/dialogTitle", this.lang, ""),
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
            "id": "3fd685a7-fda9-4739-9826-f0e7d3d10e39",
            "labelCode": "MomDataType",
            "code": "MomDataType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3fd685a7-fda9-4739-9826-f0e7d3d10e39", this.lang, "数据类型（备用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3fd685a7-fda9-4739-9826-f0e7d3d10e39/placeHolder", this.lang, ""),
            "control": {"id":"3fd685a7-fda9-4739-9826-f0e7d3d10e39","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bf6d75ab-a8a7-4a51-9fd6-0fbcfbe957e6",
            "labelCode": "MomRemarks",
            "code": "MomRemarks",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bf6d75ab-a8a7-4a51-9fd6-0fbcfbe957e6", this.lang, "备注"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bf6d75ab-a8a7-4a51-9fd6-0fbcfbe957e6/placeHolder", this.lang, ""),
            "control": {"id":"bf6d75ab-a8a7-4a51-9fd6-0fbcfbe957e6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be2dd53c-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"be2dd53c-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be2dd53c-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"be2dd53c-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "be2dd53c-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"be2dd53c-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "be2dd53c-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/be2dd53c-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"be2dd53c-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "af906d6c-8097-4403-bfda-4c58ed728ff2",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/af906d6c-8097-4403-bfda-4c58ed728ff2", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/af906d6c-8097-4403-bfda-4c58ed728ff2/placeHolder", this.lang, ""),
            "control": {"id":"af906d6c-8097-4403-bfda-4c58ed728ff2","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "94f74bc6-38b6-4118-854b-dafdecd4215c",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/94f74bc6-38b6-4118-854b-dafdecd4215c", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/94f74bc6-38b6-4118-854b-dafdecd4215c/placeHolder", this.lang, ""),
            "control": {"id":"94f74bc6-38b6-4118-854b-dafdecd4215c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "22d8bf0d-bb78-485a-aac6-336caaec9a8a",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/22d8bf0d-bb78-485a-aac6-336caaec9a8a", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/22d8bf0d-bb78-485a-aac6-336caaec9a8a/placeHolder", this.lang, ""),
            "control": {"id":"22d8bf0d-bb78-485a-aac6-336caaec9a8a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dd896eda-db01-4645-996e-604af18ac798",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dd896eda-db01-4645-996e-604af18ac798", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dd896eda-db01-4645-996e-604af18ac798/placeHolder", this.lang, ""),
            "control": {"id":"dd896eda-db01-4645-996e-604af18ac798","controltype":"text","require":false,"className":""}
        },
        {
            "id": "96ccaf6a-246b-4120-a27c-5d1b201e3eea",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/96ccaf6a-246b-4120-a27c-5d1b201e3eea", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/96ccaf6a-246b-4120-a27c-5d1b201e3eea/placeHolder", this.lang, ""),
            "control": {"id":"96ccaf6a-246b-4120-a27c-5d1b201e3eea","controltype":"text","require":false,"className":""}
        },
        {
            "id": "59b3afab-92ba-4b16-a04f-e5c2b67a4e27",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/59b3afab-92ba-4b16-a04f-e5c2b67a4e27", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/59b3afab-92ba-4b16-a04f-e5c2b67a4e27/placeHolder", this.lang, ""),
            "control": {"id":"59b3afab-92ba-4b16-a04f-e5c2b67a4e27","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1a122c94-a25d-4ccd-994e-b5d43b24cde2",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1a122c94-a25d-4ccd-994e-b5d43b24cde2", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1a122c94-a25d-4ccd-994e-b5d43b24cde2/placeHolder", this.lang, ""),
            "control": {"id":"1a122c94-a25d-4ccd-994e-b5d43b24cde2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "42469050-95ed-4163-a7ab-77ae5c0e2d75",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/42469050-95ed-4163-a7ab-77ae5c0e2d75", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/42469050-95ed-4163-a7ab-77ae5c0e2d75/placeHolder", this.lang, ""),
            "control": {"id":"42469050-95ed-4163-a7ab-77ae5c0e2d75","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3d4e56fb-2ec1-4937-8cef-f93681de4154",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3d4e56fb-2ec1-4937-8cef-f93681de4154", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3d4e56fb-2ec1-4937-8cef-f93681de4154/placeHolder", this.lang, ""),
            "control": {"id":"3d4e56fb-2ec1-4937-8cef-f93681de4154","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ce0731f0-bd39-49e3-8743-af2d38442089",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ce0731f0-bd39-49e3-8743-af2d38442089", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ce0731f0-bd39-49e3-8743-af2d38442089/placeHolder", this.lang, ""),
            "control": {"id":"ce0731f0-bd39-49e3-8743-af2d38442089","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0d2be075-6408-414a-ad97-f3253478176c",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0d2be075-6408-414a-ad97-f3253478176c", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0d2be075-6408-414a-ad97-f3253478176c/placeHolder", this.lang, ""),
            "control": {"id":"0d2be075-6408-414a-ad97-f3253478176c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b429dfef-d950-41bc-8b56-4cf620e406aa",
            "labelCode": "MomAssociatedFactory.MomAssociatedFactory_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "GCJMSYMCQGL.momAssociatedFactory_MomAssociatedFactory_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa/control/help/dialogTitle", this.lang, ""),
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
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "b19615ad-7599-4b05-b470-a9e119fd783c",
            "labelCode": "MomPlantCode",
            "code": "MomPlantCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b19615ad-7599-4b05-b470-a9e119fd783c", this.lang, "厂区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b19615ad-7599-4b05-b470-a9e119fd783c/placeHolder", this.lang, ""),
            "control": {"id":"b19615ad-7599-4b05-b470-a9e119fd783c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "81bf94ae-f56d-44ed-af06-3b46c4ae9773",
            "labelCode": "MomPlantName",
            "code": "MomPlantName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/81bf94ae-f56d-44ed-af06-3b46c4ae9773", this.lang, "厂区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/81bf94ae-f56d-44ed-af06-3b46c4ae9773/placeHolder", this.lang, ""),
            "control": {"id":"81bf94ae-f56d-44ed-af06-3b46c4ae9773","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b429dfef-d950-41bc-8b56-4cf620e406aa",
            "labelCode": "MomAssociatedFactory.MomAssociatedFactory_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "GCJMSYMCQGL.momAssociatedFactory_MomAssociatedFactory_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa/control/help/dialogTitle", this.lang, ""),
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
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'GCJMSYMCQGLForm-GCJMSYMCQGLWHForm-2549639590',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}