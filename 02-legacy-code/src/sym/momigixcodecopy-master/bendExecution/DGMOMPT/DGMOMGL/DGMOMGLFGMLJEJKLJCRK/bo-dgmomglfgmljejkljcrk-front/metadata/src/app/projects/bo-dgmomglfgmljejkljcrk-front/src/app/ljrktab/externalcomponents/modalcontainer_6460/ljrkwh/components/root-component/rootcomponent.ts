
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
import { Modalcontainer6460ljrkwhEventDeclaration } from '../../events/event';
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
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6460ljrkwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer6460ljrkwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer6460ljrkwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer6460ljrkwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer6460ljrkwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer6460ljrkwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer6460ljrkwhLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer6460ljrkwhLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer6460ljrkwhLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer6460ljrkwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer6460ljrkwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer6460ljrkwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer6460ljrkwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer6460ljrkwhChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer6460ljrkwhChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer6460ljrkwhtoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer6460ljrkwhrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer6460ljrkwhrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer6460ljrkwhrootviewmodelcopy1Handler } from '../../viewmodels/handlers/rootviewmodelcopy1handler';
import { Modalcontainer6460ljrkwhrootviewmodelmysave1Handler } from '../../viewmodels/handlers/rootviewmodelmysave1handler';
import { Modalcontainer6460ljrkwhrootviewmodelinitadd1Handler } from '../../viewmodels/handlers/rootviewmodelinitadd1handler';
import { Modalcontainer6460ljrkwhrootviewmodelOpenHiddenHelp1Handler } from '../../viewmodels/handlers/rootviewmodelopenhiddenhelp1handler';
import { Modalcontainer6460ljrkwhrootviewmodelopenHiddenHelp2Handler } from '../../viewmodels/handlers/rootviewmodelopenhiddenhelp2handler';
import { Modalcontainer6460ljrkwhrootviewmodelPopUp1Handler } from '../../viewmodels/handlers/rootviewmodelpopup1handler';
import { Modalcontainer6460ljrkwhrootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { Modalcontainer6460ljrkwhrootviewmodeltableAdd1Handler } from '../../viewmodels/handlers/rootviewmodeltableadd1handler';
import { Modalcontainer6460ljrkwhrootviewmodelmyload11Handler } from '../../viewmodels/handlers/rootviewmodelmyload11handler';
import { Modalcontainer6460ljrkwhtabToolbarItemClickHandler } from '../../viewmodels/handlers/tabtoolbaritemclickhandler';
import { Modalcontainer6460ljrkwhtabToolbarItemClick2Handler } from '../../viewmodels/handlers/tabtoolbaritemclick2handler';
import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';
import { Modalcontainer6460ljrkwhDGMOMLJCRKSYMProxy } from '../../models/dgmomljcrksymproxy';
import { Modalcontainer5248ljthhelplistRootComponent } from '../../externalcomponents/modalcontainer_5248/ljthhelplist/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_5248' : Modalcontainer5248ljthhelplistRootComponent
}

declare var System: any;
@Component({
    selector: 'app-ljrkwhz71zcomponentljrkwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJRKWH-z71z-component_ljrkwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository },
        Modalcontainer6460ljrkwhLangService,
        { provide: NAMESPACE, useValue: 'LJRKWH-z71z-component_ljrkwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6460ljrkwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer6460ljrkwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer6460ljrkwhRootViewmodelUIState },
        LJRKWHFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '5390cb88-0dbe-4f1b-b7a1-c394806c0038' },
        Modalcontainer6460ljrkwhDGMOMLJCRKSYMProxy,
        Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository,
        { provide: ViewModel, useClass: Modalcontainer6460ljrkwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer6460ljrkwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer6460ljrkwhLangService },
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
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhtoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelcopy1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelmysave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelinitadd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelOpenHiddenHelp1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelopenHiddenHelp2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelPopUp1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodeltableAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhrootviewmodelmyload11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhtabToolbarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhtabToolbarItemClick2Handler, multi: true },
        ]
})
export class Modalcontainer6460ljrkwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer6460ljrkwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6460ljrkwhLangService,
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
        this.viewModel.rootviewmodelmyload11(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_6460_ljrkwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_6460_ljrkwh_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_button-edit", this.lang, "存草稿"),
        "resourceId": "modalcontainer_6460_ljrkwh_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-edit': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-save': true,
        'button-cancel': true,
        'button-edit': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-save': 
                this.viewModel.rootviewmodelmysave1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
            case 'button-edit': 
                this.viewModel.toolBarItemClick(args);
                this.trigger('savecaogao');
                break;
        }
    }
    tabsToolbarStates = {
        'dgmomljcrkmxsymAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'tabToolbarItem-8sof': false,
        'tabToolbarItem-s8ow': false,
        'tabToolbarItem-9d0t': false,
        'tabToolbarItem-eplu': false,
    };
    tabsToolbarVisibleStates = {
        'dgmomljcrkmxsymAddButton': false,
        'tabToolbarItem-8sof': true,
        'tabToolbarItem-s8ow': true,
        'tabToolbarItem-9d0t': true,
        'tabToolbarItem-eplu': false,
    };
    dgmomljcrkmxsymTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'dgmomljcrkmxsymAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: false,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_dgmomljcrkmxsymAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.rootviewmodelOpenHiddenHelp1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-8sof',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_tabToolbarItem-8sof", this.lang, "新增"),
                    click: () => { this.viewModel.rootviewmodelopenDialog1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-s8ow',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_tabToolbarItem-s8ow", this.lang, "删除"),
                    click: () => { this.viewModel.dgmomljcrkmxsymComponentViewmodel.dgmomljcrkmxsymcomponentviewmodelbatchDelete1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-9d0t',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_tabToolbarItem-9d0t", this.lang, "批量选择货位"),
                    click: () => { this.viewModel.tabToolbarItemClick2(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-eplu',
                    disable: false,
                    visible: false,
                    title: this.langService.transform("modalcontainer_6460_ljrkwh_tabToolbarItem-eplu", this.lang, "按钮"),
                    click: () => { this.viewModel.tabToolbarItemClick(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    dgmomljcrkmxsymtabpage = this.langService.transform("modalcontainer_6460_ljrkwh_dgmomljcrkmxsym-tab-page", this.lang, "零件入库明细");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_6460_ljrkwh_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_6460_ljrkwh_Section/detail-section/subTitle", this.lang, "");

    @NgSubscription({
        name: 'addclick',
        token: 'LJRKWH-LJTHHelpList-1644508553',
        paramMapCollection: [
            {
                frameId: 'LJRKWH-z71z-component_ljrkwh_root-component',
                from: 'selectinfo',
                to: 'addlisttableinfo'
            }
        ]
    })
    public addclick(currentComponent: Modalcontainer6460ljrkwhRootComponent, eventArgs: any) {
        currentComponent.viewModel.rootviewmodeltableAdd1.call(this, eventArgs);
    }
}