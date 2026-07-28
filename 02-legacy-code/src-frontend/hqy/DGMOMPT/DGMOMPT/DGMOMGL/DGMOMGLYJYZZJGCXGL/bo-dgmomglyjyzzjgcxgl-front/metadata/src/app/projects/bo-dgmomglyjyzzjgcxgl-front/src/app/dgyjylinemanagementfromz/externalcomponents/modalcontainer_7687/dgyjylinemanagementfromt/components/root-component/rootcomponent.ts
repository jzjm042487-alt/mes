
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
import { Modalcontainer7687dgyjylinemanagementfromtEventDeclaration } from '../../events/event';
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

import { Modalcontainer7687dgyjylinemanagementfromtRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository } from '../../models/dgyjylinemanagementrepository';
import { Modalcontainer7687dgyjylinemanagementfromtLangService } from '../../lang/lang-pipe';

import { Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer7687dgyjylinemanagementfromtLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer7687dgyjylinemanagementfromtAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer7687dgyjylinemanagementfromtEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer7687dgyjylinemanagementfromtSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer7687dgyjylinemanagementfromtCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer7687dgyjylinemanagementfromtmethod1Handler } from '../../viewmodels/handlers/method1handler';
import { Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler } from '../../viewmodels/handlers/rootviewmodelbeforesave1handler';
import { DgYjylineManagementFromTFrmControllerService as DgYjylineManagementFromTFrmControllerService1 } from '../../services/dgyjylinemanagementfromt_frm_controller';
import { Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy } from '../../models/dgyjylinemanagementproxy';

@Component({
    selector: 'app-dgyjylinemanagementfromths1lcomponentdgyjylinemanagementfromtrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository },
        Modalcontainer7687dgyjylinemanagementfromtLangService,
        { provide: NAMESPACE, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState },
        DgYjylineManagementFromTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy,
        Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository,
        { provide: ViewModel, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer7687dgyjylinemanagementfromtEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer7687dgyjylinemanagementfromtLangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtmethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler, multi: true },
]
})
export class Modalcontainer7687dgyjylinemanagementfromtRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer7687dgyjylinemanagementfromtRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7687dgyjylinemanagementfromtLangService,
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
                'button-save': !this.viewModel.stateMachine['canSave'],
                'button-cancel': !this.viewModel.stateMachine['canCancel'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-save': true,
            'button-cancel': true,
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
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_7687_dgyjylinemanagementfromt_button-save",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_7687_dgyjylinemanagementfromt_button-cancel",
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

            case 'button-save': 
                this.viewModel.rootviewmodelbeforeSave1(args);
                this.trigger('Save');
                break;
            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
}