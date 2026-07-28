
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
import { Modalcontainer3991workprocessmaincardEventDeclaration } from '../../events/event';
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

import { Modalcontainer3991workprocessmaincardRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository } from '../../models/dgmomglhqysymcjgxwhrepository';
import { Modalcontainer3991workprocessmaincardLangService } from '../../lang/lang-pipe';

import { Modalcontainer3991workprocessmaincardRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer3991workprocessmaincardRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer3991workprocessmaincardRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer3991workprocessmaincardLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer3991workprocessmaincardLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer3991workprocessmaincardLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer3991workprocessmaincardLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer3991workprocessmaincardAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer3991workprocessmaincardEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer3991workprocessmaincardSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer3991workprocessmaincardCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer3991workprocessmaincardChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer3991workprocessmaincardChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer3991workprocessmaincardrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer3991workprocessmaincardrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHProxy } from '../../models/dgmomglhqysymcjgxwhproxy';

@Component({
    selector: 'app-workprocessmaincardh3mncomponentworkprocessmaincardrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'WorkProcessmainCard-h3mn-component_workprocessmaincard_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository },
        Modalcontainer3991workprocessmaincardLangService,
        { provide: NAMESPACE, useValue: 'WorkProcessmainCard-h3mn-component_workprocessmaincard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3991workprocessmaincardRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer3991workprocessmaincardRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer3991workprocessmaincardRootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '21a84d87-431b-4428-ba3f-dd538fa7c7ec' },
        Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHProxy,
        Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository,
        { provide: ViewModel, useClass: Modalcontainer3991workprocessmaincardRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer3991workprocessmaincardEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer3991workprocessmaincardLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardrootviewmodelSaveAndClose1Handler, multi: true },
        ]
})
export class Modalcontainer3991workprocessmaincardRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer3991workprocessmaincardRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3991workprocessmaincardLangService,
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
        "text": this.langService.transform("modalcontainer_3991_workprocessmaincard_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_3991_workprocessmaincard_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_3991_workprocessmaincard_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_3991_workprocessmaincard_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_3991_workprocessmaincard_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_3991_workprocessmaincard_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_3991_workprocessmaincard_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_3991_workprocessmaincard_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.rootviewmodelSaveAndClose1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = {
        'dgmomglcjgxwhsAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'dgmomglcjgxwhsRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
    };
    tabsToolbarVisibleStates = {
        'dgmomglcjgxwhsAddButton': true,
        'dgmomglcjgxwhsRemoveButton': true,
    };
    dgmomglcjgxwhsTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'dgmomglcjgxwhsAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhsAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.dgmomglcjgxwhsComponentViewmodel.dgmomglcjgxwhsAddItem1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'dgmomglcjgxwhsRemoveButton',
                    disable: !this.viewModel.stateMachine['canRemoveDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhsRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.dgmomglcjgxwhsComponentViewmodel.rootviewmodelbatchDelete1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    dgmomglcjgxwhstabpage = this.langService.transform("modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhs-tab-page", this.lang, "车间维护子表");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_3991_workprocessmaincard_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_3991_workprocessmaincard_Section/detail-section/subTitle", this.lang, "");
}