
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
import { Modalcontainer1923dgmomglykrwcardEventDeclaration } from '../../events/event';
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
import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer1923dgmomglykrwcardRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository } from '../../models/dgmomglykrwrepository';
import { Modalcontainer1923dgmomglykrwcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer1923dgmomglykrwcardRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer1923dgmomglykrwcardRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer1923dgmomglykrwcardRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer1923dgmomglykrwcardLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer1923dgmomglykrwcardLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer1923dgmomglykrwcardLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer1923dgmomglykrwcardLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer1923dgmomglykrwcardAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer1923dgmomglykrwcardEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer1923dgmomglykrwcardSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer1923dgmomglykrwcardCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer1923dgmomglykrwcardChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer1923dgmomglykrwcardChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer1923dgmomglykrwcardrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer1923dgmomglykrwcardrootviewmodelmysave1Handler } from '../../viewmodels/handlers/rootviewmodelmysave1handler';
import { Modalcontainer1923dgmomglykrwcardtabToolbarItemClickHandler } from '../../viewmodels/handlers/tabtoolbaritemclickhandler';
import { Modalcontainer1923dgmomglykrwcardmomEmployeeldMomEmployeeldCodeLookupPickedHandler } from '../../viewmodels/handlers/momemployeeldmomemployeeldcodelookuppickedhandler';
import { Modalcontainer1923dgmomglykrwcardtabToolbarItemClick2Handler } from '../../viewmodels/handlers/tabtoolbaritemclick2handler';
import { Modalcontainer1923dgmomglykrwcardrootviewmodelmyloadinit1Handler } from '../../viewmodels/handlers/rootviewmodelmyloadinit1handler';
import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWProxy } from '../../models/dgmomglykrwproxy';

@Component({
    selector: 'app-dgmomglykrwcarduvlrcomponentdgmomglykrwcardrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository },
        Modalcontainer1923dgmomglykrwcardLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer1923dgmomglykrwcardRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer1923dgmomglykrwcardRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer1923dgmomglykrwcardRootViewmodelUIState },
        DGMOMGLYKRWCardFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWProxy,
        Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository,
        { provide: ViewModel, useClass: Modalcontainer1923dgmomglykrwcardRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer1923dgmomglykrwcardEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer1923dgmomglykrwcardLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardrootviewmodelmysave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardtabToolbarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardmomEmployeeldMomEmployeeldCodeLookupPickedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardtabToolbarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardrootviewmodelmyloadinit1Handler, multi: true },
]
})
export class Modalcontainer1923dgmomglykrwcardRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('helpId')
    helpId: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer1923dgmomglykrwcardRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1923dgmomglykrwcardLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private componentManagerService: ComponentManagerService,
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
                'toolBarItem-2qgx': false,
                'button-save': !this.viewModel.stateMachine['canSave'],
                'button-cancel': !this.viewModel.stateMachine['canCancel'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
            'toolBarItem-2qgx': false,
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
                
        this.stateMachine.stateChange.subscribe(() => {
    
        const states = {
                'dgmomglykrwmxAddButton': this.viewModel.stateMachine['pagedisabled'],
                'dgmomglykrwmxRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
                'tabToolbarItem-zfh5': this.viewModel.stateMachine['pagedisabled'],
        }; 
        this.tabsToolbarStates.next(states);
        });
        this.stateMachine.stateChange.subscribe(() => {
    
        const visibleStates = {
            'dgmomglykrwmxAddButton': true,
            'dgmomglykrwmxRemoveButton': true,
            'tabToolbarItem-zfh5': true,
        };
        this.tabsToolbarVisibleStates.next(visibleStates);
        });
    }

    ngAfterViewInit(): void {
        this.componentManagerService.appendControl('helpId', this.helpId);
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
        this.viewModel.rootviewmodelmyloadinit1(); 
    } 
    helpIdLookupPicked = (data) => {
        return this.viewModel.momEmployeeldMomEmployeeldCodeLookupPicked.call(this, data);
    }; 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-2qgx",
        "text": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_toolBarItem-2qgx", this.lang, "删除"),
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_toolBarItem-2qgx",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_1923_dgmomglykrwcard_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_1923_dgmomglykrwcard_button-cancel",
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
                this.viewModel.rootviewmodelmysave1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    dgmomglykrwmxTabToolbar = {
        position: 'inHead',
        contents: [
            {
                id: 'dgmomglykrwmxAddButton',
                disable: this.viewModel.stateMachine['pagedisabled'],
                visible: true,
                title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_dgmomglykrwmxAddButton", this.lang, "新增"),
                click: () => { this.viewModel.dgmomglykrwmxComponentViewmodel.dgmomglykrwmxAddItem1(); },
                appearance: {
                    "class": "btn btn-secondary f-btn-ml"
                }
            },
            {
                id: 'dgmomglykrwmxRemoveButton',
                disable: !this.viewModel.stateMachine['canRemoveDetail'],
                visible: true,
                title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_dgmomglykrwmxRemoveButton", this.lang, "删除"),
                click: () => { this.viewModel.dgmomglykrwmxComponentViewmodel.dgmomglykrwmxcomponentviewmodelbatchDelete1(); },
                appearance: {
                    "class": "btn btn-secondary f-btn-ml"
                }
            },
            {
                id: 'tabToolbarItem-zfh5',
                disable: this.viewModel.stateMachine['pagedisabled'],
                visible: true,
                title: this.langService.transform("modalcontainer_1923_dgmomglykrwcard_tabToolbarItem-zfh5", this.lang, "批量选择货位"),
                click: () => { this.viewModel.dgmomglykrwmxComponentViewmodel.rootviewmodelopenBatchEditDialog1(); },
                appearance: {
                    "class": "btn btn-secondary f-btn-ml"
                }
            }
        ]
    }
    dgmomglykrwmxtabpage = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_dgmomglykrwmx-tab-page", this.lang, "烘焙任务明细");
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    }
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_Section/detail-section/subTitle", this.lang, "");
    LookupEdithelpIdDialogTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/helpId/dialogTitle", this.lang, "");
    helpId_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/helpId/placeHolder", this.lang, "");
    helpIdQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
}