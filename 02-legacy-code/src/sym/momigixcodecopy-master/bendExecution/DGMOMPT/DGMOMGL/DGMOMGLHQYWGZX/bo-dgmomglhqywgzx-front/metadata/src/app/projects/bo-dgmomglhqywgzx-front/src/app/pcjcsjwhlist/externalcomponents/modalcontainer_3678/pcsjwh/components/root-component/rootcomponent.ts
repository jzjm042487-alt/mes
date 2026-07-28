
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
import { Modalcontainer3678pcsjwhEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer3678pcsjwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository } from '../../models/dgmomglsympcjcsjwhrepository';
import { Modalcontainer3678pcsjwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer3678pcsjwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer3678pcsjwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer3678pcsjwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer3678pcsjwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer3678pcsjwhLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer3678pcsjwhLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer3678pcsjwhLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer3678pcsjwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer3678pcsjwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer3678pcsjwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer3678pcsjwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer3678pcsjwhChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer3678pcsjwhChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer3678pcsjwhsubmitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { Modalcontainer3678pcsjwhcancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { Modalcontainer3678pcsjwhrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHProxy } from '../../models/dgmomglsympcjcsjwhproxy';

@Component({
    selector: 'app-pcsjwhkpgfcomponentpcsjwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PCSJWH-kpgf-component_pcsjwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository },
        Modalcontainer3678pcsjwhLangService,
        { provide: NAMESPACE, useValue: 'PCSJWH-kpgf-component_pcsjwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3678pcsjwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer3678pcsjwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer3678pcsjwhRootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '265715ae-d1fa-4256-acae-5a5738f57db2' },
        Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHProxy,
        Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository,
        { provide: ViewModel, useClass: Modalcontainer3678pcsjwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer3678pcsjwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer3678pcsjwhLangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
        { provide: WEBAPI_PREFIX_TOKEN, useFactory: resolveBasePath, deps:[ GSPFrameworkCommonService ] },
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
        FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS,

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhsubmitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhcancelSubmitWithDataId1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhrootviewmodelSaveAndClose1Handler, multi: true },
        ]
})
export class Modalcontainer3678pcsjwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer3678pcsjwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3678pcsjwhLangService,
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
        this.viewModel.Load1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_3678_pcsjwh_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_3678_pcsjwh_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_3678_pcsjwh_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_3678_pcsjwh_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_3678_pcsjwh_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_3678_pcsjwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_3678_pcsjwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_3678_pcsjwh_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-approve",
        "text": this.langService.transform("modalcontainer_3678_pcsjwh_button-approve", this.lang, "提交审批"),
        "resourceId": "modalcontainer_3678_pcsjwh_button-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel-approve",
        "text": this.langService.transform("modalcontainer_3678_pcsjwh_button-cancel-approve", this.lang, "取消提交审批"),
        "resourceId": "modalcontainer_3678_pcsjwh_button-cancel-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-approve': !this.viewModel.stateMachine['canApprove'],
        'button-cancel-approve': !this.viewModel.stateMachine['canCancelApprove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'button-approve': false,
        'button-cancel-approve': false,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.rootviewmodelSaveAndClose1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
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
        'dgmomglsympcjcsjwhmxAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'dgmomglsympcjcsjwhmxRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
    };
    tabsToolbarVisibleStates = {
        'dgmomglsympcjcsjwhmxAddButton': true,
        'dgmomglsympcjcsjwhmxRemoveButton': true,
    };
    dgmomglsympcjcsjwhmxTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'dgmomglsympcjcsjwhmxAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmxAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.dgmomglsympcjcsjwhmxComponentViewmodel.dgmomglsympcjcsjwhmxAddItem1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'dgmomglsympcjcsjwhmxRemoveButton',
                    disable: !this.viewModel.stateMachine['canRemoveDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmxRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.dgmomglsympcjcsjwhmxComponentViewmodel.rootviewmodelbatchDelete1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    dgmomglsympcjcsjwhmxtabpage = this.langService.transform("modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmx-tab-page", this.lang, "修正系数");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_3678_pcsjwh_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_3678_pcsjwh_Section/detail-section/subTitle", this.lang, "");
}