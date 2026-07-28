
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
import { Modalcontainer7725reportdeviceconEventDeclaration } from '../../events/event';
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

import { Modalcontainer7725reportdeviceconRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository } from '../../models/dgmomglsczxbzbgrepository';
import { Modalcontainer7725reportdeviceconLangService } from '../../lang/lang-pipe';

import { Modalcontainer7725reportdeviceconRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer7725reportdeviceconRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer7725reportdeviceconRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer7725reportdeviceconLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer7725reportdeviceconLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer7725reportdeviceconLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer7725reportdeviceconLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer7725reportdeviceconAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer7725reportdeviceconEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer7725reportdeviceconSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer7725reportdeviceconCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer7725reportdeviceconChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer7725reportdeviceconChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer7725reportdeviceconbuttonClickHandler } from '../../viewmodels/handlers/buttonclickhandler';
import { Modalcontainer7725reportdeviceconbuttonClick2Handler } from '../../viewmodels/handlers/buttonclick2handler';
import { Modalcontainer7725reportdeviceconrootviewmodelbuttonClick1Handler } from '../../viewmodels/handlers/rootviewmodelbuttonclick1handler';
import { Modalcontainer7725reportdeviceconrootviewmodelbuttonClick21Handler } from '../../viewmodels/handlers/rootviewmodelbuttonclick21handler';
import { Modalcontainer7725reportdeviceconrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { ReportDeviceConFrmControllerService as ReportDeviceConFrmControllerService1 } from '../../services/reportdevicecon_frm_controller';
import { Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGProxy } from '../../models/dgmomglsczxbzbgproxy';

@Component({
    selector: 'app-reportdevicecon3khlcomponentreportdeviceconrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'ReportDeviceCon-3khl-component_reportdevicecon_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository },
        Modalcontainer7725reportdeviceconLangService,
        { provide: NAMESPACE, useValue: 'ReportDeviceCon-3khl-component_reportdevicecon' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7725reportdeviceconRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer7725reportdeviceconRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer7725reportdeviceconRootViewmodelUIState },
        ReportDeviceConFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'ab29cc8e-7a32-418d-9772-14127a8f3786' },
        Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGProxy,
        Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository,
        { provide: ViewModel, useClass: Modalcontainer7725reportdeviceconRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer7725reportdeviceconEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer7725reportdeviceconLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconbuttonClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconbuttonClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconrootviewmodelbuttonClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconrootviewmodelbuttonClick21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7725reportdeviceconrootviewmodelClose1Handler, multi: true },
        ]
})
export class Modalcontainer7725reportdeviceconRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer7725reportdeviceconRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7725reportdeviceconLangService,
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
        "text": this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_button-edit",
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
                this.viewModel.Add1(args);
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
    Buttonbutton_save = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_button-save", this.lang, "确认");
}