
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
import { Modalcontainer2114qthcrkwhEventDeclaration } from '../../events/event';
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

import { Modalcontainer2114qthcrkwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { Modalcontainer2114qthcrkwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2114qthcrkwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer2114qthcrkwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer2114qthcrkwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer2114qthcrkwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer2114qthcrkwhLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer2114qthcrkwhLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer2114qthcrkwhLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer2114qthcrkwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer2114qthcrkwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer2114qthcrkwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer2114qthcrkwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer2114qthcrkwhChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer2114qthcrkwhChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer2114qthcrkwhrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer2114qthcrkwhrootviewmodelmysave1Handler } from '../../viewmodels/handlers/rootviewmodelmysave1handler';
import { Modalcontainer2114qthcrkwhrootviewmodelmyload11Handler } from '../../viewmodels/handlers/rootviewmodelmyload11handler';
import { Modalcontainer2114qthcrkwhtabToolbarItemClickHandler } from '../../viewmodels/handlers/tabtoolbaritemclickhandler';
import { Modalcontainer2114qthcrkwhrootviewmodelcuncaogao1Handler } from '../../viewmodels/handlers/rootviewmodelcuncaogao1handler';
import { Modalcontainer2114qthcrkwhrootviewmodelcopy1Handler } from '../../viewmodels/handlers/rootviewmodelcopy1handler';
import { Modalcontainer2114qthcrkwhrootviewmodeltableAdd1Handler } from '../../viewmodels/handlers/rootviewmodeltableadd1handler';
import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKProxy } from '../../models/dgmomglljjckglslcrkproxy';

@Component({
    selector: 'app-qthcrkwh6s0ncomponentqthcrkwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'QTHCRKWH-6s0n-component_qthcrkwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository },
        Modalcontainer2114qthcrkwhLangService,
        { provide: NAMESPACE, useValue: 'QTHCRKWH-6s0n-component_qthcrkwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2114qthcrkwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer2114qthcrkwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer2114qthcrkwhRootViewmodelUIState },
        QTHCRKWHFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '7a54e220-a720-4494-a21d-d893b4faed5b' },
        Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKProxy,
        Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository,
        { provide: ViewModel, useClass: Modalcontainer2114qthcrkwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer2114qthcrkwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer2114qthcrkwhLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodelmysave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodelmyload11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhtabToolbarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodelcuncaogao1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodelcopy1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2114qthcrkwhrootviewmodeltableAdd1Handler, multi: true },
        ]
})
export class Modalcontainer2114qthcrkwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer2114qthcrkwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2114qthcrkwhLangService,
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
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_2114_qthcrkwh_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_2114_qthcrkwh_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_2114_qthcrkwh_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_2114_qthcrkwh_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_2114_qthcrkwh_button-save", this.lang, "提交"),
        "resourceId": "modalcontainer_2114_qthcrkwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_2114_qthcrkwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_2114_qthcrkwh_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-6b9b",
        "text": this.langService.transform("modalcontainer_2114_qthcrkwh_toolBarItem-6b9b", this.lang, "存草稿"),
        "resourceId": "modalcontainer_2114_qthcrkwh_toolBarItem-6b9b",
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
        'toolBarItem-6b9b': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'toolBarItem-6b9b': true,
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
                this.viewModel.rootviewmodelmysave1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
            case 'toolBarItem-6b9b': 
                this.viewModel.rootviewmodelcuncaogao1(args);
                this.trigger('cuncaogao');
                break;
        }
    }
    tabsToolbarStates = {
        'ljslcrkmxAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'ljslcrkmxRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
        'tabToolbarItem-yb99': false,
    };
    tabsToolbarVisibleStates = {
        'ljslcrkmxAddButton': true,
        'ljslcrkmxRemoveButton': true,
        'tabToolbarItem-yb99': false,
    };
    ljslcrkmxTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'ljslcrkmxAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_ljslcrkmxAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.ljslcrkmxComponentViewmodel.ljslcrkmxAddItem1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'ljslcrkmxRemoveButton',
                    disable: !this.viewModel.stateMachine['canRemoveDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_ljslcrkmxRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.ljslcrkmxComponentViewmodel.rootviewmodelbatchDelete1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-yb99',
                    disable: false,
                    visible: false,
                    title: this.langService.transform("modalcontainer_2114_qthcrkwh_tabToolbarItem-yb99", this.lang, "按钮"),
                    click: () => { this.viewModel.tabToolbarItemClick(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    ljslcrkmxtabpage = this.langService.transform("modalcontainer_2114_qthcrkwh_ljslcrkmx-tab-page", this.lang, "申领出入库明细");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_2114_qthcrkwh_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_2114_qthcrkwh_Section/detail-section/subTitle", this.lang, "");
}