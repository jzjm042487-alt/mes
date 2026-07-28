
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
import { Modalcontainer0695partreturnhistoryEventDeclaration } from '../../events/event';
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

import { Modalcontainer0695partreturnhistoryRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer0695partreturnhistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer0695partreturnhistoryRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer0695partreturnhistoryRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer0695partreturnhistoryRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer0695partreturnhistoryLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer0695partreturnhistoryLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer0695partreturnhistoryLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer0695partreturnhistoryLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer0695partreturnhistoryAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer0695partreturnhistoryEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer0695partreturnhistorySave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer0695partreturnhistoryCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer0695partreturnhistoryChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer0695partreturnhistoryChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer0695partreturnhistoryrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer0695partreturnhistorytabToolbarItemClickHandler } from '../../viewmodels/handlers/tabtoolbaritemclickhandler';
import { PartReturnhistoryFrmControllerService as PartReturnhistoryFrmControllerService1 } from '../../services/partreturnhistory_frm_controller';
import { Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMProxy } from '../../models/dgmomljcrksymproxy';

@Component({
    selector: 'app-partreturnhistory2f7hcomponentpartreturnhistoryrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartReturnhistory-2f7h-component_partreturnhistory_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository },
        Modalcontainer0695partreturnhistoryLangService,
        { provide: NAMESPACE, useValue: 'PartReturnhistory-2f7h-component_partreturnhistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0695partreturnhistoryRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer0695partreturnhistoryRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer0695partreturnhistoryRootViewmodelUIState },
        PartReturnhistoryFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '142a65b2-5ae8-407c-bc24-17d94e080cc5' },
        Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMProxy,
        Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository,
        { provide: ViewModel, useClass: Modalcontainer0695partreturnhistoryRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer0695partreturnhistoryEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer0695partreturnhistoryLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistorySave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistoryrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0695partreturnhistorytabToolbarItemClickHandler, multi: true },
        ]
})
export class Modalcontainer0695partreturnhistoryRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer0695partreturnhistoryRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0695partreturnhistoryLangService,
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
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_0695_partreturnhistory_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_0695_partreturnhistory_button-cancel",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-cancel': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-cancel': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = {
        'dgmomljcrkmxsymAddButton': !this.viewModel.stateMachine['canhongchong'],
    };
    tabsToolbarVisibleStates = {
        'dgmomljcrkmxsymAddButton': true,
    };
    dgmomljcrkmxsymTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'dgmomljcrkmxsymAddButton',
                    disable: !this.viewModel.stateMachine['canhongchong'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_0695_partreturnhistory_dgmomljcrkmxsymAddButton", this.lang, "红冲"),
                    click: () => { this.viewModel.tabToolbarItemClick(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn-primary",
                    }
            }
        ]
    }
    dgmomljcrkmxsymtabpage = this.langService.transform("modalcontainer_0695_partreturnhistory_dgmomljcrkmxsym-tab-page", this.lang, "零件退库明细");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_0695_partreturnhistory_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_0695_partreturnhistory_Section/detail-section/subTitle", this.lang, "");
}