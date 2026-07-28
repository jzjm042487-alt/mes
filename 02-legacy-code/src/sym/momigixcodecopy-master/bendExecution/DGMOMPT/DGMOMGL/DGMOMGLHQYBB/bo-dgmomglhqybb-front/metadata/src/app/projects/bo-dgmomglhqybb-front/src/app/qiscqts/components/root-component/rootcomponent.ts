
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
import { Search1Handler } from '../../viewmodels/handlers/search1handler';
import { RemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { View1Handler } from '../../viewmodels/handlers/view1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Filter1Handler } from '../../viewmodels/handlers/filter1handler';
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
        FrameworkSessionService,
        UriService,
        DGMOMGLLJJCKGLKCMXProxy,
        DGMOMGLLJJCKGLKCMXRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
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
        { provide: FORM_ID, useValue: "84fe1be4-8efa-4fad-8e4f-80acd802a2dd" },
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
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-view': !this.viewModel.stateMachine['canView'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
            'button-view': true,
            'button-delete': true,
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
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    }
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "4825534c-00b1-44bc-8d94-19f744f34a99",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4825534c-00b1-44bc-8d94-19f744f34a99", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4825534c-00b1-44bc-8d94-19f744f34a99/placeHolder", this.lang, ""),
            "control": {"id":"4825534c-00b1-44bc-8d94-19f744f34a99","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "72523a75-ffe4-4043-a169-2995daf5cbeb",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/72523a75-ffe4-4043-a169-2995daf5cbeb", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/72523a75-ffe4-4043-a169-2995daf5cbeb/placeHolder", this.lang, ""),
            "control": {"id":"72523a75-ffe4-4043-a169-2995daf5cbeb","controltype":"text","require":false}
        },
        {
            "id": "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
            "labelCode": "MomMaterialId.MomMaterialId_MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8a886b6e-4b62-4b2e-b5db-3812726f5ed5", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8a886b6e-4b62-4b2e-b5db-3812726f5ed5/placeHolder", this.lang, ""),
            "control": {"id":"8a886b6e-4b62-4b2e-b5db-3812726f5ed5","controltype":"text","require":false}
        },
        {
            "id": "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2aae92ff-7dc0-4f1b-848c-c93f66b75843", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2aae92ff-7dc0-4f1b-848c-c93f66b75843/placeHolder", this.lang, ""),
            "control": {"id":"2aae92ff-7dc0-4f1b-848c-c93f66b75843","controltype":"text","require":false}
        },
        {
            "id": "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d0562b83-a464-44e0-bbd5-75ef78ee0b5f", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d0562b83-a464-44e0-bbd5-75ef78ee0b5f/placeHolder", this.lang, ""),
            "control": {"id":"d0562b83-a464-44e0-bbd5-75ef78ee0b5f","controltype":"text","require":false}
        },
        {
            "id": "b6265993-ed95-4021-bb99-5e54723bc345",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b6265993-ed95-4021-bb99-5e54723bc345", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b6265993-ed95-4021-bb99-5e54723bc345/placeHolder", this.lang, ""),
            "control": {"id":"b6265993-ed95-4021-bb99-5e54723bc345","controltype":"text","require":false}
        },
        {
            "id": "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
            "labelCode": "MomOverdueIdentification",
            "code": "MomOverdueIdentification",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62", this.lang, "超期标识"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/control/enumValues/1", this.lang, "已处理")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "4825534c-00b1-44bc-8d94-19f744f34a99",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4825534c-00b1-44bc-8d94-19f744f34a99", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4825534c-00b1-44bc-8d94-19f744f34a99/placeHolder", this.lang, ""),
            "control": {"id":"4825534c-00b1-44bc-8d94-19f744f34a99","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "72523a75-ffe4-4043-a169-2995daf5cbeb",
            "labelCode": "MomMaterialId.MomMaterialId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/72523a75-ffe4-4043-a169-2995daf5cbeb", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/72523a75-ffe4-4043-a169-2995daf5cbeb/placeHolder", this.lang, ""),
            "control": {"id":"72523a75-ffe4-4043-a169-2995daf5cbeb","controltype":"text","require":false}
        },
        {
            "id": "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
            "labelCode": "MomMaterialId.MomMaterialId_MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8a886b6e-4b62-4b2e-b5db-3812726f5ed5", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8a886b6e-4b62-4b2e-b5db-3812726f5ed5/placeHolder", this.lang, ""),
            "control": {"id":"8a886b6e-4b62-4b2e-b5db-3812726f5ed5","controltype":"text","require":false}
        },
        {
            "id": "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2aae92ff-7dc0-4f1b-848c-c93f66b75843", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2aae92ff-7dc0-4f1b-848c-c93f66b75843/placeHolder", this.lang, ""),
            "control": {"id":"2aae92ff-7dc0-4f1b-848c-c93f66b75843","controltype":"text","require":false}
        },
        {
            "id": "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d0562b83-a464-44e0-bbd5-75ef78ee0b5f", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d0562b83-a464-44e0-bbd5-75ef78ee0b5f/placeHolder", this.lang, ""),
            "control": {"id":"d0562b83-a464-44e0-bbd5-75ef78ee0b5f","controltype":"text","require":false}
        },
        {
            "id": "b6265993-ed95-4021-bb99-5e54723bc345",
            "labelCode": "MomWarehouseId.MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b6265993-ed95-4021-bb99-5e54723bc345", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b6265993-ed95-4021-bb99-5e54723bc345/placeHolder", this.lang, ""),
            "control": {"id":"b6265993-ed95-4021-bb99-5e54723bc345","controltype":"text","require":false}
        },
        {
            "id": "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
            "labelCode": "MomOverdueIdentification",
            "code": "MomOverdueIdentification",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62", this.lang, "超期标识"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/control/enumValues/0", this.lang, "未处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/control/enumValues/1", this.lang, "已处理")
                    }]
            }
        }]
                
                
}