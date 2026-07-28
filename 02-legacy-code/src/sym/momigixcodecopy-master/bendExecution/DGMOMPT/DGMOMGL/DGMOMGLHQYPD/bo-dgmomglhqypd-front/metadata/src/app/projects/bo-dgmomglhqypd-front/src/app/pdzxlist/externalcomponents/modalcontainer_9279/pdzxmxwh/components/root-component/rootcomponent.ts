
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
import { Modalcontainer9279pdzxmxwhEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer9279pdzxmxwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository } from '../../models/dgmomglhqypdmxberepository';
import { Modalcontainer9279pdzxmxwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer9279pdzxmxwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer9279pdzxmxwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer9279pdzxmxwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer9279pdzxmxwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer9279pdzxmxwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer9279pdzxmxwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer9279pdzxmxwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer9279pdzxmxwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer9279pdzxmxwhRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer9279pdzxmxwhrootviewmodelinitload1Handler } from '../../viewmodels/handlers/rootviewmodelinitload1handler';
import { Modalcontainer9279pdzxmxwhrootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { Modalcontainer9279pdzxmxwhrootLoad1Handler } from '../../viewmodels/handlers/rootload1handler';
import { Modalcontainer9279pdzxmxwhrootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { Modalcontainer9279pdzxmxwhrootInit21Handler } from '../../viewmodels/handlers/rootinit21handler';
import { PDZXMXWHFrmControllerService as PDZXMXWHFrmControllerService1 } from '../../services/pdzxmxwh_frm_controller';
import { Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEProxy } from '../../models/dgmomglhqypdmxbeproxy';

@Component({
    selector: 'app-pdzxmxwhxae4componentpdzxmxwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PDZXMXWH-xae4-component_pdzxmxwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository },
        Modalcontainer9279pdzxmxwhLangService,
        { provide: NAMESPACE, useValue: 'PDZXMXWH-xae4-component_pdzxmxwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer9279pdzxmxwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer9279pdzxmxwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer9279pdzxmxwhRootViewmodelUIState },
        PDZXMXWHFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEProxy,
        Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository,
        { provide: ViewModel, useClass: Modalcontainer9279pdzxmxwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer9279pdzxmxwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer9279pdzxmxwhLangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhrootviewmodelinitload1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhrootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhrootLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhrootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhrootInit21Handler, multi: true },
]
})
export class Modalcontainer9279pdzxmxwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer9279pdzxmxwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer9279pdzxmxwhLangService,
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
                'button-save': !this.viewModel.stateMachine['canSave'],
                'button-cancel': !this.viewModel.stateMachine['canCancel'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': false,
            'button-edit': true,
            'button-save': true,
            'button-cancel': true,
            'button-delete': false,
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
        this.viewModel.rootviewmodelinitload1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_9279_pdzxmxwh_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_9279_pdzxmxwh_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_9279_pdzxmxwh_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_9279_pdzxmxwh_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_9279_pdzxmxwh_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_9279_pdzxmxwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_9279_pdzxmxwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_9279_pdzxmxwh_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_9279_pdzxmxwh_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_9279_pdzxmxwh_button-delete",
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
            case 'button-save': 
                this.viewModel.rootviewmodeltoolBarItemClick1(args);
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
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
    querySchemeContainerIhjl = {
        position: 'inHead',
        contents: [
        ]
    }
    SectionqueryschemecontainerihjlMainTitle = this.langService.transform("modalcontainer_9279_pdzxmxwh_Section/query-scheme-container-ihjl/mainTitle", this.lang, "");
    SectionqueryschemecontainerihjlSubTitle = this.langService.transform("modalcontainer_9279_pdzxmxwh_Section/query-scheme-container-ihjl/subTitle", this.lang, "");
    QuerySolutionqueryschemeihjl = this.langService.transform("modalcontainer_9279_pdzxmxwh_query-scheme-ihjl", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemeihjl = [
        {
            "id": "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/891ec1dd-0a47-40e6-9583-0c64680b1bf0", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/891ec1dd-0a47-40e6-9583-0c64680b1bf0/placeHolder", this.lang, ""),
            "control": {"id":"891ec1dd-0a47-40e6-9583-0c64680b1bf0","controltype":"text","require":false}
        },
        {
            "id": "187902f9-754f-452c-b9b2-f3b3db7c112b",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation(MomGoodsAllocationId)",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/187902f9-754f-452c-b9b2-f3b3db7c112b", this.lang, "货位"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/187902f9-754f-452c-b9b2-f3b3db7c112b/placeHolder", this.lang, ""),
            "control": {"id":"187902f9-754f-452c-b9b2-f3b3db7c112b","controltype":"text","require":false}
        },
        {
            "id": "d63a843a-926c-4228-b197-493a599ea61e",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "code": "MomSpecifications(MomMaterialId)",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/d63a843a-926c-4228-b197-493a599ea61e", this.lang, "规格"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/d63a843a-926c-4228-b197-493a599ea61e/placeHolder", this.lang, ""),
            "control": {"id":"d63a843a-926c-4228-b197-493a599ea61e","controltype":"text","require":false}
        },
        {
            "id": "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/bcbe0610-0f05-4cb1-b9e2-7d1db9408e44", this.lang, "牌号"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/bcbe0610-0f05-4cb1-b9e2-7d1db9408e44/placeHolder", this.lang, ""),
            "control": {"id":"bcbe0610-0f05-4cb1-b9e2-7d1db9408e44","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryschemeihjl = [
        {
            "id": "891ec1dd-0a47-40e6-9583-0c64680b1bf0",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/891ec1dd-0a47-40e6-9583-0c64680b1bf0", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/891ec1dd-0a47-40e6-9583-0c64680b1bf0/placeHolder", this.lang, ""),
            "control": {"id":"891ec1dd-0a47-40e6-9583-0c64680b1bf0","controltype":"text","require":false}
        },
        {
            "id": "187902f9-754f-452c-b9b2-f3b3db7c112b",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation(MomGoodsAllocationId)",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/187902f9-754f-452c-b9b2-f3b3db7c112b", this.lang, "货位"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/187902f9-754f-452c-b9b2-f3b3db7c112b/placeHolder", this.lang, ""),
            "control": {"id":"187902f9-754f-452c-b9b2-f3b3db7c112b","controltype":"text","require":false}
        },
        {
            "id": "d63a843a-926c-4228-b197-493a599ea61e",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "code": "MomSpecifications(MomMaterialId)",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/d63a843a-926c-4228-b197-493a599ea61e", this.lang, "规格"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/d63a843a-926c-4228-b197-493a599ea61e/placeHolder", this.lang, ""),
            "control": {"id":"d63a843a-926c-4228-b197-493a599ea61e","controltype":"text","require":false}
        },
        {
            "id": "bcbe0610-0f05-4cb1-b9e2-7d1db9408e44",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)",
            "name": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/bcbe0610-0f05-4cb1-b9e2-7d1db9408e44", this.lang, "牌号"),
            "placeHolder": this.langService.transform("modalcontainer_9279_pdzxmxwh_QueryScheme/query-scheme-ihjl/bcbe0610-0f05-4cb1-b9e2-7d1db9408e44/placeHolder", this.lang, ""),
            "control": {"id":"bcbe0610-0f05-4cb1-b9e2-7d1db9408e44","controltype":"text","require":false}
        }]
                
                
}