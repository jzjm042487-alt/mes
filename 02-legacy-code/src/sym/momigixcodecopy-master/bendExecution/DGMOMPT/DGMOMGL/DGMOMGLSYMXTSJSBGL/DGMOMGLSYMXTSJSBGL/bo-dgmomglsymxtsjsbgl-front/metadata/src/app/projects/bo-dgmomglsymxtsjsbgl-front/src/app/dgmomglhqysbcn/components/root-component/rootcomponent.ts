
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
import { EventDeclaration } from '../../events/event';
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
import { AppContext, FORM_ID,  PARAM_TYPE_TRANSFORM_TOKEN } from '@farris/devkit';
import { BE_SESSION_HANDLING_STRATEGY_TOKEN } from '@farris/bef';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { RootViewmodel } from '../../viewmodels/rootviewmodel';
import { DGMOMGLSYMXTSJSBTZRepository } from '../../models/dgmomglsymxtsjsbtzrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { rootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelrefresh1Handler } from '../../viewmodels/handlers/rootviewmodelrefresh1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelmethod11Handler } from '../../viewmodels/handlers/rootviewmodelmethod11handler';
import { rightdatagridcomponentviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rightdatagridcomponentviewmodelremoverows1handler';
import { rightdatagridcomponentviewmodelRemove1Handler } from '../../viewmodels/handlers/rightdatagridcomponentviewmodelremove1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodeldelete1Handler } from '../../viewmodels/handlers/rootviewmodeldelete1handler';
import { rootviewmodelmethod12Handler } from '../../viewmodels/handlers/rootviewmodelmethod12handler';
import { rootviewmodelmethod13Handler } from '../../viewmodels/handlers/rootviewmodelmethod13handler';
import { rootviewmodelopenDialog4Handler } from '../../viewmodels/handlers/rootviewmodelopendialog4handler';
import { rootviewmodelmethod14Handler } from '../../viewmodels/handlers/rootviewmodelmethod14handler';
import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglhqysbcn_frm_controller';
import { DGMOMGLSYMXTSJSBTZProxy } from '../../models/dgmomglsymxtsjsbtzproxy';
import { Modalcontainer8029dgmomglhqysbcnxqcardRootComponent } from '../../externalcomponents/modalcontainer_8029/dgmomglhqysbcnxqcard/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_8029' : Modalcontainer8029dgmomglhqysbcnxqcardRootComponent
}

declare var System: any;
@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQySBCNFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '173007e3-f426-4be7-a975-402fecbce267' },
        DGMOMGLSYMXTSJSBTZProxy,
        DGMOMGLSYMXTSJSBTZRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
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

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "fcc06634-7d5e-4827-b815-23f16c05c959" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "UnifiedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelrefresh1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmethod11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rightdatagridcomponentviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rightdatagridcomponentviewmodelRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeldelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmethod12Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmethod13Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog4Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmethod14Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: RootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private frameworkService: FrameworkService,
        private applicationParamsService: ApplicationParamService,
        private verifyService: VerifyDetailService,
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
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
        this.viewModel.rootviewmodelLoad1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "toolBarItem-5dpy",
        "text": this.langService.transform("toolBarItem-5dpy", this.lang, "新增"),
        "resourceId": "toolBarItem-5dpy",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-1zbx",
        "text": this.langService.transform("toolBarItem-1zbx", this.lang, "修改"),
        "resourceId": "toolBarItem-1zbx",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-1v8d",
        "text": this.langService.transform("toolBarItem-1v8d", this.lang, "删除"),
        "resourceId": "toolBarItem-1v8d",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'toolBarItem-5dpy': false,
        'toolBarItem-1zbx': false,
        'toolBarItem-1v8d': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'toolBarItem-5dpy': true,
        'toolBarItem-1zbx': true,
        'toolBarItem-1v8d': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'toolBarItem-5dpy': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'toolBarItem-1zbx': 
                this.viewModel.rootviewmodelmethod12(args);
                break;
            case 'toolBarItem-1v8d': 
                this.viewModel.rootviewmodeldelete1(args);
                break;
        }
    }
    noahToolbarItems = [{
        "id": "toolBarItem-0rl6",
        "text": this.langService.transform("toolBarItem-0rl6", this.lang, "新增"),
        "resourceId": "toolBarItem-0rl6",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-wlqk",
        "text": this.langService.transform("toolBarItem-wlqk", this.lang, "按钮"),
        "resourceId": "toolBarItem-wlqk",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-t6kp",
        "text": this.langService.transform("toolBarItem-t6kp", this.lang, "按钮"),
        "resourceId": "toolBarItem-t6kp",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-alkf",
        "text": this.langService.transform("toolBarItem-alkf", this.lang, "新增"),
        "resourceId": "toolBarItem-alkf",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-fvm8",
        "text": this.langService.transform("toolBarItem-fvm8", this.lang, "修改"),
        "resourceId": "toolBarItem-fvm8",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-3e6j",
        "text": this.langService.transform("toolBarItem-3e6j", this.lang, "删除"),
        "resourceId": "toolBarItem-3e6j",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-tcwt",
        "text": this.langService.transform("toolBarItem-tcwt", this.lang, "按钮"),
        "resourceId": "toolBarItem-tcwt",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-sk8l",
        "text": this.langService.transform("toolBarItem-sk8l", this.lang, "按钮"),
        "resourceId": "toolBarItem-sk8l",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-3iny",
        "text": this.langService.transform("toolBarItem-3iny", this.lang, "按钮"),
        "resourceId": "toolBarItem-3iny",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-53q9",
        "text": this.langService.transform("toolBarItem-53q9", this.lang, "测试按钮"),
        "resourceId": "toolBarItem-53q9",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-i7ll",
        "text": this.langService.transform("toolBarItem-i7ll", this.lang, "新增"),
        "resourceId": "toolBarItem-i7ll",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-nrif",
        "text": this.langService.transform("toolBarItem-nrif", this.lang, "修改"),
        "resourceId": "toolBarItem-nrif",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    noahToolbarItemsStates = new BehaviorSubject({});
    noahToolbarItemsVisibleStates = new BehaviorSubject({});

    noahClickHandler (args) {
        
        switch (args.id) {

            case 'toolBarItem-alkf': 
                this.viewModel.rootviewmodelmethod11(args);
                break;
            case 'toolBarItem-fvm8': 
                this.viewModel.rootviewmodelmethod12(args);
                break;
            case 'toolBarItem-3e6j': 
                this.viewModel.rootviewmodelmethod13(args);
                break;
            case 'toolBarItem-i7ll': 
                this.viewModel.rootviewmodelopenDialog4(args);
                break;
            case 'toolBarItem-nrif': 
                this.viewModel.rootviewmodelmethod14(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };

    @NgSubscription({
        name: 'SaveClick',
        token: 'DGMOMGLHQySBCN-DGMOMGLHQYSBCNXQCard-6519938851',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.rootviewmodelLoad1.call(this, eventArgs);
    }
}