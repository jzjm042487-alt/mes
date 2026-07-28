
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
import { Modalcontainer2433gcjmhqyjdglcardformEventDeclaration } from '../../events/event';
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

import { Modalcontainer2433gcjmhqyjdglcardformRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository } from '../../models/gcjmhqyjdglrepository';
import { Modalcontainer2433gcjmhqyjdglcardformLangService } from '../../lang/lang-pipe';

import { Modalcontainer2433gcjmhqyjdglcardformRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer2433gcjmhqyjdglcardformRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer2433gcjmhqyjdglcardformRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer2433gcjmhqyjdglcardformLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer2433gcjmhqyjdglcardformLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer2433gcjmhqyjdglcardformLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer2433gcjmhqyjdglcardformLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer2433gcjmhqyjdglcardformAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer2433gcjmhqyjdglcardformEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer2433gcjmhqyjdglcardformSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer2433gcjmhqyjdglcardformCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer2433gcjmhqyjdglcardformChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer2433gcjmhqyjdglcardformChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer2433gcjmhqyjdglcardformrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer2433gcjmhqyjdglcardformrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLProxy } from '../../models/gcjmhqyjdglproxy';

@Component({
    selector: 'app-gcjmhqyjdglcardforms30scomponentgcjmhqyjdglcardformrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GCJMHQYJDGLCardForm-s30s-component_gcjmhqyjdglcardform_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository },
        Modalcontainer2433gcjmhqyjdglcardformLangService,
        { provide: NAMESPACE, useValue: 'GCJMHQYJDGLCardForm-s30s-component_gcjmhqyjdglcardform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2433gcjmhqyjdglcardformRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer2433gcjmhqyjdglcardformRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer2433gcjmhqyjdglcardformRootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'f426dba1-90a6-4753-8165-4af1886e19cd' },
        Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLProxy,
        Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository,
        { provide: ViewModel, useClass: Modalcontainer2433gcjmhqyjdglcardformRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer2433gcjmhqyjdglcardformEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer2433gcjmhqyjdglcardformLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2433gcjmhqyjdglcardformrootviewmodelClose1Handler, multi: true },
        ]
})
export class Modalcontainer2433gcjmhqyjdglcardformRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer2433gcjmhqyjdglcardformRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2433gcjmhqyjdglcardformLangService,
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
        "text": this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_2433_gcjmhqyjdglcardform_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_2433_gcjmhqyjdglcardform_button-edit",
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
    Buttonbutton_save = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_button-save", this.lang, "保存");
    Buttonbutton_cancel = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_button-cancel", this.lang, "取消");
}