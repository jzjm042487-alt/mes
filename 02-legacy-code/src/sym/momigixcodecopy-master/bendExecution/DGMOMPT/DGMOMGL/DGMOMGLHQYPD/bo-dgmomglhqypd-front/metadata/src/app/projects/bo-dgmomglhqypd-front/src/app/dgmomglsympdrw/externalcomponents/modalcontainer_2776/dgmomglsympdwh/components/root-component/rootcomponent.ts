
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
import { Modalcontainer2776dgmomglsympdwhEventDeclaration } from '../../events/event';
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

import { Modalcontainer2776dgmomglsympdwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository } from '../../models/dgmomglsympdrepository';
import { Modalcontainer2776dgmomglsympdwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2776dgmomglsympdwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer2776dgmomglsympdwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer2776dgmomglsympdwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer2776dgmomglsympdwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer2776dgmomglsympdwhLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer2776dgmomglsympdwhLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer2776dgmomglsympdwhLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer2776dgmomglsympdwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer2776dgmomglsympdwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer2776dgmomglsympdwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer2776dgmomglsympdwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer2776dgmomglsympdwhChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer2776dgmomglsympdwhChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer2776dgmomglsympdwhtoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer2776dgmomglsympdwhrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer2776dgmomglsympdwhrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer2776dgmomglsympdwhrootviewmodelmyload1Handler } from '../../viewmodels/handlers/rootviewmodelmyload1handler';
import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDProxy } from '../../models/dgmomglsympdproxy';

@Component({
    selector: 'app-dgmomglsympdwhuzybcomponentdgmomglsympdwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository },
        Modalcontainer2776dgmomglsympdwhLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2776dgmomglsympdwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer2776dgmomglsympdwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer2776dgmomglsympdwhRootViewmodelUIState },
        DGMOMGLSYMPDWHFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDProxy,
        Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository,
        { provide: ViewModel, useClass: Modalcontainer2776dgmomglsympdwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer2776dgmomglsympdwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer2776dgmomglsympdwhLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhtoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhrootviewmodelmyload1Handler, multi: true },
]
})
export class Modalcontainer2776dgmomglsympdwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer2776dgmomglsympdwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2776dgmomglsympdwhLangService,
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
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
            'button-save': this.viewModel['uiState']['addshow'],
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
        this.viewModel.rootviewmodelmyload1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_2776_dgmomglsympdwh_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_2776_dgmomglsympdwh_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_2776_dgmomglsympdwh_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_2776_dgmomglsympdwh_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_2776_dgmomglsympdwh_button-save", this.lang, "确定"),
        "resourceId": "modalcontainer_2776_dgmomglsympdwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_2776_dgmomglsympdwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_2776_dgmomglsympdwh_button-cancel",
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
                this.viewModel.toolBarItemClick(args);
                this.trigger('saveclick');
                this.trigger('editsaveclick');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
}