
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
import { Modalcontainer3191qthcviewEventDeclaration } from '../../events/event';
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

import { Modalcontainer3191qthcviewRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { Modalcontainer3191qthcviewLangService } from '../../lang/lang-pipe';

import { Modalcontainer3191qthcviewRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer3191qthcviewRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer3191qthcviewRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer3191qthcviewLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer3191qthcviewLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer3191qthcviewLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer3191qthcviewLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer3191qthcviewAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer3191qthcviewEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer3191qthcviewSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer3191qthcviewCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer3191qthcviewChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer3191qthcviewChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer3191qthcviewrootviewmodelhongchong1Handler } from '../../viewmodels/handlers/rootviewmodelhongchong1handler';
import { QTHCVIEWFrmControllerService as QTHCVIEWFrmControllerService1 } from '../../services/qthcview_frm_controller';
import { Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKProxy } from '../../models/dgmomglljjckglslcrkproxy';

@Component({
    selector: 'app-qthcviewp49qcomponentqthcviewrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'QTHCVIEW-p49q-component_qthcview_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKRepository },
        Modalcontainer3191qthcviewLangService,
        { provide: NAMESPACE, useValue: 'QTHCVIEW-p49q-component_qthcview' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3191qthcviewRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer3191qthcviewRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer3191qthcviewRootViewmodelUIState },
        QTHCVIEWFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '100d2d9b-e4a0-4b94-8a42-d869d06f453e' },
        Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKProxy,
        Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKRepository,
        { provide: ViewModel, useClass: Modalcontainer3191qthcviewRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer3191qthcviewEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer3191qthcviewLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3191qthcviewrootviewmodelhongchong1Handler, multi: true },
        ]
})
export class Modalcontainer3191qthcviewRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer3191qthcviewRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3191qthcviewLangService,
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
        "text": this.langService.transform("modalcontainer_3191_qthcview_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_3191_qthcview_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_3191_qthcview_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_3191_qthcview_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_3191_qthcview_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_3191_qthcview_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_3191_qthcview_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_3191_qthcview_button-cancel",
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
                this.viewModel.Save1(args);
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
        }
    }
    tabsToolbarStates = {
        'ljslcrkmxAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'ljslcrkmxRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
        'tabToolbarItem-hlyy': false,
    };
    tabsToolbarVisibleStates = {
        'ljslcrkmxAddButton': false,
        'ljslcrkmxRemoveButton': false,
        'tabToolbarItem-hlyy': true,
    };
    ljslcrkmxTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'ljslcrkmxAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: false,
                    title: this.langService.transform("modalcontainer_3191_qthcview_ljslcrkmxAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.ljslcrkmxComponentViewmodel.ljslcrkmxAddItem1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'ljslcrkmxRemoveButton',
                    disable: !this.viewModel.stateMachine['canRemoveDetail'],
                    visible: false,
                    title: this.langService.transform("modalcontainer_3191_qthcview_ljslcrkmxRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.ljslcrkmxComponentViewmodel.ljslcrkmxRemoveItem1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-hlyy',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_3191_qthcview_tabToolbarItem-hlyy", this.lang, "红冲"),
                    click: () => { this.viewModel.rootviewmodelhongchong1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    ljslcrkmxtabpage = this.langService.transform("modalcontainer_3191_qthcview_ljslcrkmx-tab-page", this.lang, "申领出入库明细");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_3191_qthcview_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_3191_qthcview_Section/detail-section/subTitle", this.lang, "");
}