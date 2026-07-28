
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
import { DGMOMGLLJJCKGLKCMXRepository } from '../../models/dgmomglljjckglkcmxrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Save1Handler } from '../../viewmodels/handlers/save1handler';
import { Cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { rootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { toolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { OverdueQuerySYMFrmControllerService as OverdueQuerySYMFrmControllerService1 } from '../../services/overduequerysym_frm_controller';
import { DGMOMGLLJJCKGLKCMXProxy } from '../../models/dgmomglljjckglkcmxproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLLJJCKGLKCMXRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        OverdueQuerySYMFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMGLLJJCKGLKCMXProxy,
        DGMOMGLLJJCKGLKCMXRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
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
        { provide: FORM_ID, useValue: "0b1343c1-1358-475a-b7d7-509e9343cf35" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick2Handler, multi: true },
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
                'toolBarItem-sdn2': !this.viewModel.stateMachine['canEdit'],
                'button-save': !this.viewModel.stateMachine['canSave'],
                'button-cancel': !this.viewModel.stateMachine['canCancel'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
                'toolBarItem-adij': false,
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': false,
            'toolBarItem-sdn2': true,
            'button-save': true,
            'button-cancel': false,
            'button-delete': false,
            'toolBarItem-adij': true,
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
        this.viewModel.Load1(); 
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
        "id": "toolBarItem-sdn2",
        "text": this.langService.transform("toolBarItem-sdn2", this.lang, "编辑"),
        "resourceId": "toolBarItem-sdn2",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("button-save", this.lang, "保存"),
        "resourceId": "button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("button-cancel", this.lang, "取消"),
        "resourceId": "button-cancel",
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
        "id": "toolBarItem-adij",
        "text": this.langService.transform("toolBarItem-adij", this.lang, "超期标识"),
        "resourceId": "toolBarItem-adij",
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
                this.viewModel.Add1(args);
                break;
            case 'toolBarItem-sdn2': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.rootviewmodeltoolBarItemClick1(args);
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
                break;
            case 'toolBarItem-adij': 
                this.viewModel.toolBarItemClick2(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeContainerP6n2 = {
        position: 'inHead',
        contents: [
        ]
    }
    Sectionqueryschemecontainerp6n2MainTitle = this.langService.transform("Section/query-scheme-container-p6n2/mainTitle", this.lang, "");
    Sectionqueryschemecontainerp6n2SubTitle = this.langService.transform("Section/query-scheme-container-p6n2/subTitle", this.lang, "");
    QuerySolutionqueryschemep6n2 = this.langService.transform("query-scheme-p6n2", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemep6n2 = [
        {
            "id": "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/2eb6b3a3-c25a-4eda-9522-ac16427a4d08", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/2eb6b3a3-c25a-4eda-9522-ac16427a4d08/placeHolder", this.lang, ""),
            "control": {"id":"2eb6b3a3-c25a-4eda-9522-ac16427a4d08","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "cf183cf0-224e-476e-8c4b-117f04f18c18",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/cf183cf0-224e-476e-8c4b-117f04f18c18", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/cf183cf0-224e-476e-8c4b-117f04f18c18/placeHolder", this.lang, ""),
            "control": {"id":"cf183cf0-224e-476e-8c4b-117f04f18c18","controltype":"text","require":false}
        },
        {
            "id": "afdcd068-f9fe-426c-b775-0d1f88782641",
            "labelCode": "MomMaterialId.MomMaterialId_MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/afdcd068-f9fe-426c-b775-0d1f88782641", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/afdcd068-f9fe-426c-b775-0d1f88782641/placeHolder", this.lang, ""),
            "control": {"id":"afdcd068-f9fe-426c-b775-0d1f88782641","controltype":"text","require":false}
        },
        {
            "id": "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac/placeHolder", this.lang, ""),
            "control": {"id":"a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac","controltype":"text","require":false}
        },
        {
            "id": "1a11aee7-ad53-4a61-9561-108d03f3b583",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/1a11aee7-ad53-4a61-9561-108d03f3b583", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/1a11aee7-ad53-4a61-9561-108d03f3b583/placeHolder", this.lang, ""),
            "control": {"id":"1a11aee7-ad53-4a61-9561-108d03f3b583","controltype":"text","require":false}
        },
        {
            "id": "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/b83f5767-52da-4cd9-9ccd-b86a0b85e1cf", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/b83f5767-52da-4cd9-9ccd-b86a0b85e1cf/placeHolder", this.lang, ""),
            "control": {"id":"b83f5767-52da-4cd9-9ccd-b86a0b85e1cf","controltype":"text","require":false}
        },
        {
            "id": "66668b04-8aa6-4262-8ea2-939bf223ac18",
            "labelCode": "MomOverdueIdentification",
            "code": "MomOverdueIdentification",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18", this.lang, "超期标识"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/control/enumValues/1", this.lang, "已处理")
                    }]
            }
        }]
    presetFieldConfigsqueryschemep6n2 = [
        {
            "id": "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/2eb6b3a3-c25a-4eda-9522-ac16427a4d08", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/2eb6b3a3-c25a-4eda-9522-ac16427a4d08/placeHolder", this.lang, ""),
            "control": {"id":"2eb6b3a3-c25a-4eda-9522-ac16427a4d08","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "cf183cf0-224e-476e-8c4b-117f04f18c18",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/cf183cf0-224e-476e-8c4b-117f04f18c18", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/cf183cf0-224e-476e-8c4b-117f04f18c18/placeHolder", this.lang, ""),
            "control": {"id":"cf183cf0-224e-476e-8c4b-117f04f18c18","controltype":"text","require":false}
        },
        {
            "id": "afdcd068-f9fe-426c-b775-0d1f88782641",
            "labelCode": "MomMaterialId.MomMaterialId_MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/afdcd068-f9fe-426c-b775-0d1f88782641", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/afdcd068-f9fe-426c-b775-0d1f88782641/placeHolder", this.lang, ""),
            "control": {"id":"afdcd068-f9fe-426c-b775-0d1f88782641","controltype":"text","require":false}
        },
        {
            "id": "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac/placeHolder", this.lang, ""),
            "control": {"id":"a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac","controltype":"text","require":false}
        },
        {
            "id": "1a11aee7-ad53-4a61-9561-108d03f3b583",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/1a11aee7-ad53-4a61-9561-108d03f3b583", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/1a11aee7-ad53-4a61-9561-108d03f3b583/placeHolder", this.lang, ""),
            "control": {"id":"1a11aee7-ad53-4a61-9561-108d03f3b583","controltype":"text","require":false}
        },
        {
            "id": "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/b83f5767-52da-4cd9-9ccd-b86a0b85e1cf", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/b83f5767-52da-4cd9-9ccd-b86a0b85e1cf/placeHolder", this.lang, ""),
            "control": {"id":"b83f5767-52da-4cd9-9ccd-b86a0b85e1cf","controltype":"text","require":false}
        },
        {
            "id": "66668b04-8aa6-4262-8ea2-939bf223ac18",
            "labelCode": "MomOverdueIdentification",
            "code": "MomOverdueIdentification",
            "name": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18", this.lang, "超期标识"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/control/enumValues/1", this.lang, "已处理")
                    }]
            }
        }]
                
                
}