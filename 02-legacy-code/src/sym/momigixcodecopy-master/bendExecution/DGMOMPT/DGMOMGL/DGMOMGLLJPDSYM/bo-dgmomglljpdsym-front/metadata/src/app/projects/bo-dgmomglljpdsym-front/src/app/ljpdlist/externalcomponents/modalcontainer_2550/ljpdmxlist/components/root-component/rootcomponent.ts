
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
import { Modalcontainer2550ljpdmxlistEventDeclaration } from '../../events/event';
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

import { Modalcontainer2550ljpdmxlistRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository } from '../../models/dgmomglljpdsymmxrepository';
import { Modalcontainer2550ljpdmxlistLangService } from '../../lang/lang-pipe';

import { Modalcontainer2550ljpdmxlistRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer2550ljpdmxlistRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer2550ljpdmxlistRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer2550ljpdmxlistLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer2550ljpdmxlistAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer2550ljpdmxlistEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer2550ljpdmxlistSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer2550ljpdmxlistCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer2550ljpdmxlistRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer2550ljpdmxlisttoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer2550ljpdmxlistrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer2550ljpdmxlistcomponentOnInitHandler } from '../../viewmodels/handlers/componentoninithandler';
import { Modalcontainer2550ljpdmxlisttoolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { Modalcontainer2550ljpdmxlisttoolBarItemClick3Handler } from '../../viewmodels/handlers/toolbaritemclick3handler';
import { LJPDMXListFrmControllerService as LJPDMXListFrmControllerService1 } from '../../services/ljpdmxlist_frm_controller';
import { Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXProxy } from '../../models/dgmomglljpdsymmxproxy';

@Component({
    selector: 'app-ljpdmxlists4s3componentljpdmxlistrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJPDMXList-s4s3-component_ljpdmxlist_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository },
        Modalcontainer2550ljpdmxlistLangService,
        { provide: NAMESPACE, useValue: 'LJPDMXList-s4s3-component_ljpdmxlist' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2550ljpdmxlistRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer2550ljpdmxlistRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer2550ljpdmxlistRootViewmodelUIState },
        LJPDMXListFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXProxy,
        Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository,
        { provide: ViewModel, useClass: Modalcontainer2550ljpdmxlistRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer2550ljpdmxlistEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer2550ljpdmxlistLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlisttoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlistcomponentOnInitHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlisttoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2550ljpdmxlisttoolBarItemClick3Handler, multi: true },
]
})
export class Modalcontainer2550ljpdmxlistRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer2550ljpdmxlistRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2550ljpdmxlistLangService,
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
                'toolBarItem-z6w9': !this.viewModel.stateMachine['canSave'],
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
            'toolBarItem-z6w9': true,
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
        this.viewModel.componentOnInit(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_2550_ljpdmxlist_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_2550_ljpdmxlist_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_2550_ljpdmxlist_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_2550_ljpdmxlist_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_2550_ljpdmxlist_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_2550_ljpdmxlist_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_2550_ljpdmxlist_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_2550_ljpdmxlist_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_2550_ljpdmxlist_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_2550_ljpdmxlist_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-z6w9",
        "text": this.langService.transform("modalcontainer_2550_ljpdmxlist_toolBarItem-z6w9", this.lang, "结束盘点"),
        "resourceId": "modalcontainer_2550_ljpdmxlist_toolBarItem-z6w9",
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
                this.viewModel.toolBarItemClick3(args);
                break;
            case 'button-save': 
                this.viewModel.toolBarItemClick(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
                break;
            case 'toolBarItem-z6w9': 
                this.viewModel.toolBarItemClick2(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
}