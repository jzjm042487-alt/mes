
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
import { Modalcontainer4310dgyjychangefactorsfromtEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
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

import { Modalcontainer4310dgyjychangefactorsfromtRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsRepository } from '../../models/dgyjychangefactorsrepository';
import { Modalcontainer4310dgyjychangefactorsfromtLangService } from '../../lang/lang-pipe';

import { Modalcontainer4310dgyjychangefactorsfromtRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer4310dgyjychangefactorsfromtRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer4310dgyjychangefactorsfromtRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer4310dgyjychangefactorsfromtLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer4310dgyjychangefactorsfromtLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer4310dgyjychangefactorsfromtLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer4310dgyjychangefactorsfromtLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer4310dgyjychangefactorsfromtAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer4310dgyjychangefactorsfromtEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer4310dgyjychangefactorsfromtSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer4310dgyjychangefactorsfromtCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer4310dgyjychangefactorsfromtChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer4310dgyjychangefactorsfromtChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer4310dgyjychangefactorsfromtrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer4310dgyjychangefactorsfromttoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { DgYjyChangeFactorsFromTFrmControllerService as DgYjyChangeFactorsFromTFrmControllerService1 } from '../../services/dgyjychangefactorsfromt_frm_controller';
import { Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsProxy } from '../../models/dgyjychangefactorsproxy';

@Component({
    selector: 'app-dgyjychangefactorsfromt488acomponentdgyjychangefactorsfromtrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DgYjyChangeFactorsFromT-488a-component_dgyjychangefactorsfromt_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsRepository },
        Modalcontainer4310dgyjychangefactorsfromtLangService,
        { provide: NAMESPACE, useValue: 'DgYjyChangeFactorsFromT-488a-component_dgyjychangefactorsfromt' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer4310dgyjychangefactorsfromtRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer4310dgyjychangefactorsfromtRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer4310dgyjychangefactorsfromtRootViewmodelUIState },
        DgYjyChangeFactorsFromTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsProxy,
        Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsRepository,
        { provide: ViewModel, useClass: Modalcontainer4310dgyjychangefactorsfromtRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer4310dgyjychangefactorsfromtEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer4310dgyjychangefactorsfromtLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromtrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4310dgyjychangefactorsfromttoolBarItemClickHandler, multi: true },
]
})
export class Modalcontainer4310dgyjychangefactorsfromtRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer4310dgyjychangefactorsfromtRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4310dgyjychangefactorsfromtLangService,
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
                    'showType': 'all'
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
        "text": this.langService.transform("modalcontainer_4310_dgyjychangefactorsfromt_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_4310_dgyjychangefactorsfromt_button-save",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_4310_dgyjychangefactorsfromt_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_4310_dgyjychangefactorsfromt_button-cancel",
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
                this.viewModel.toolBarItemClick(args);
                this.trigger('save');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
}