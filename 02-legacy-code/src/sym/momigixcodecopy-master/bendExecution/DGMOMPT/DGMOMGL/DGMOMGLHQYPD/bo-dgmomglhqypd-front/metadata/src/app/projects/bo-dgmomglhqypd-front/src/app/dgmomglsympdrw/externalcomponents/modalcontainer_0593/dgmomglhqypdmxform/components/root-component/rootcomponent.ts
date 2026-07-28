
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
import { Modalcontainer0593dgmomglhqypdmxformEventDeclaration } from '../../events/event';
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

import { Modalcontainer0593dgmomglhqypdmxformRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository } from '../../models/dgmomglhqypdmxberepository';
import { Modalcontainer0593dgmomglhqypdmxformLangService } from '../../lang/lang-pipe';

import { Modalcontainer0593dgmomglhqypdmxformRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer0593dgmomglhqypdmxformRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer0593dgmomglhqypdmxformRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer0593dgmomglhqypdmxformLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer0593dgmomglhqypdmxformAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer0593dgmomglhqypdmxformEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer0593dgmomglhqypdmxformSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer0593dgmomglhqypdmxformCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer0593dgmomglhqypdmxformRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer0593dgmomglhqypdmxformtoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer0593dgmomglhqypdmxformrootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { Modalcontainer0593dgmomglhqypdmxformrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer0593dgmomglhqypdmxformrootviewmodelinitload1Handler } from '../../viewmodels/handlers/rootviewmodelinitload1handler';
import { Modalcontainer0593dgmomglhqypdmxformtoolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { Modalcontainer0593dgmomglhqypdmxformrootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { Modalcontainer0593dgmomglhqypdmxformtoolBarItemClick3Handler } from '../../viewmodels/handlers/toolbaritemclick3handler';
import { DGMOMGLHQYPDMXFormFrmControllerService as DGMOMGLHQYPDMXFormFrmControllerService1 } from '../../services/dgmomglhqypdmxform_frm_controller';
import { Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEProxy } from '../../models/dgmomglhqypdmxbeproxy';

@Component({
    selector: 'app-dgmomglhqypdmxformkr2rcomponentdgmomglhqypdmxformrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository },
        Modalcontainer0593dgmomglhqypdmxformLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0593dgmomglhqypdmxformRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer0593dgmomglhqypdmxformRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer0593dgmomglhqypdmxformRootViewmodelUIState },
        DGMOMGLHQYPDMXFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEProxy,
        Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository,
        { provide: ViewModel, useClass: Modalcontainer0593dgmomglhqypdmxformRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer0593dgmomglhqypdmxformEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer0593dgmomglhqypdmxformLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformtoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformrootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformrootviewmodelinitload1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformtoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformrootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformtoolBarItemClick3Handler, multi: true },
]
})
export class Modalcontainer0593dgmomglhqypdmxformRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer0593dgmomglhqypdmxformRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0593dgmomglhqypdmxformLangService,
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
                'button-edit': false,
                'button-save': false,
                'button-cancel': false,
                'button-delete': !this.viewModel.stateMachine['canRemove'],
                'toolBarItem-a726': false,
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': false,
            'button-edit': this.viewModel['uiState']['mainpandianstate'],
            'button-save': true,
            'button-cancel': true,
            'button-delete': false,
            'toolBarItem-a726': false,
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
        "text": this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-a726",
        "text": this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_toolBarItem-a726", this.lang, "666"),
        "resourceId": "modalcontainer_0593_dgmomglhqypdmxform_toolBarItem-a726",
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
            case 'toolBarItem-a726': 
                this.viewModel.toolBarItemClick3(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
}