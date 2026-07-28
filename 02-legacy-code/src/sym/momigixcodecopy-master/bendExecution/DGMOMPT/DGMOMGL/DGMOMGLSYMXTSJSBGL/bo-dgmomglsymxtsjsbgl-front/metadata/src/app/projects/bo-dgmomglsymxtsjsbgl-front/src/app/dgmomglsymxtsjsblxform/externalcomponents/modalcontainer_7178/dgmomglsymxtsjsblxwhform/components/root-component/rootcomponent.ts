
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
import { Modalcontainer7178dgmomglsymxtsjsblxwhformEventDeclaration } from '../../events/event';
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

import { Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository } from '../../models/dgmomglsymxtsjsblxrepository';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformsubmitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformcancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelmethod1Handler } from '../../viewmodels/handlers/rootviewmodelmethod1handler';
import { DGMOMGLSYMXTSJSBLXWHFormFrmControllerService as DGMOMGLSYMXTSJSBLXWHFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsblxwhform_frm_controller';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXProxy } from '../../models/dgmomglsymxtsjsblxproxy';

@Component({
    selector: 'app-dgmomglsymxtsjsblxwhformpc83componentdgmomglsymxtsjsblxwhformrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMXTSJSBLXWHForm-pc83-component_dgmomglsymxtsjsblxwhform_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository },
        Modalcontainer7178dgmomglsymxtsjsblxwhformLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMXTSJSBLXWHForm-pc83-component_dgmomglsymxtsjsblxwhform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodelUIState },
        DGMOMGLSYMXTSJSBLXWHFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '88d94ecc-9651-4aa4-9e0e-87f58bfffc09' },
        Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXProxy,
        Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository,
        { provide: ViewModel, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer7178dgmomglsymxtsjsblxwhformLangService },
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

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformsubmitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformcancelSubmitWithDataId1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelmethod1Handler, multi: true },
        ]
})
export class Modalcontainer7178dgmomglsymxtsjsblxwhformRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer7178dgmomglsymxtsjsblxwhformRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7178dgmomglsymxtsjsblxwhformLangService,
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
        "text": this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': false,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelmethod1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    Buttonbutton_approve = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-approve", this.lang, "提交");
    Buttonbutton_cancel_approve = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-cancel-approve", this.lang, "取消提交");
    Buttonbutton_save = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-save", this.lang, "保存");
    Buttonbutton_cancel = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-cancel", this.lang, "取消");
}