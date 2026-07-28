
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
import { Modalcontainer3328ljckwhEventDeclaration } from '../../events/event';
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

import { Modalcontainer3328ljckwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer3328ljckwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer3328ljckwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer3328ljckwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer3328ljckwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer3328ljckwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer3328ljckwhLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer3328ljckwhLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer3328ljckwhLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer3328ljckwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer3328ljckwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer3328ljckwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer3328ljckwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer3328ljckwhChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer3328ljckwhChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer3328ljckwhtoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer3328ljckwhrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer3328ljckwhrootviewmodelcopyck1Handler } from '../../viewmodels/handlers/rootviewmodelcopyck1handler';
import { Modalcontainer3328ljckwhrootviewmodelinitadd1Handler } from '../../viewmodels/handlers/rootviewmodelinitadd1handler';
import { Modalcontainer3328ljckwhrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer3328ljckwhrootviewmodelmysave1Handler } from '../../viewmodels/handlers/rootviewmodelmysave1handler';
import { Modalcontainer3328ljckwhrootviewmodelmyload11Handler } from '../../viewmodels/handlers/rootviewmodelmyload11handler';
import { Modalcontainer3328ljckwhtabToolbarItemClickHandler } from '../../viewmodels/handlers/tabtoolbaritemclickhandler';
import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';
import { Modalcontainer3328ljckwhDGMOMLJCRKSYMProxy } from '../../models/dgmomljcrksymproxy';

@Component({
    selector: 'app-ljckwh0uzvcomponentljckwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJCKWH-0uzv-component_ljckwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository },
        Modalcontainer3328ljckwhLangService,
        { provide: NAMESPACE, useValue: 'LJCKWH-0uzv-component_ljckwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3328ljckwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer3328ljckwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer3328ljckwhRootViewmodelUIState },
        LJCKWHFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'd340debb-4291-4581-86f1-a244a359fe74' },
        Modalcontainer3328ljckwhDGMOMLJCRKSYMProxy,
        Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository,
        { provide: ViewModel, useClass: Modalcontainer3328ljckwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer3328ljckwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer3328ljckwhLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhtoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhrootviewmodelcopyck1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhrootviewmodelinitadd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhrootviewmodelmysave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhrootviewmodelmyload11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhtabToolbarItemClickHandler, multi: true },
        ]
})
export class Modalcontainer3328ljckwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer3328ljckwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3328ljckwhLangService,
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
        "text": this.langService.transform("modalcontainer_3328_ljckwh_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_3328_ljckwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_3328_ljckwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_3328_ljckwh_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-n8ru",
        "text": this.langService.transform("modalcontainer_3328_ljckwh_toolBarItem-n8ru", this.lang, "存草稿"),
        "resourceId": "modalcontainer_3328_ljckwh_toolBarItem-n8ru",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'toolBarItem-n8ru': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-save': true,
        'button-cancel': true,
        'toolBarItem-n8ru': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-save': 
                this.viewModel.rootviewmodelmysave1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'toolBarItem-n8ru': 
                this.viewModel.toolBarItemClick(args);
                break;
        }
    }
    tabsToolbarStates = {
        'tabToolbarItem-tnm4': false,
        'tabToolbarItem-e7fy': false,
        'tabToolbarItem-75js': false,
        'dgmomljcrkmxsymAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'tabToolbarItem-subs': false,
    };
    tabsToolbarVisibleStates = {
        'tabToolbarItem-tnm4': true,
        'tabToolbarItem-e7fy': true,
        'tabToolbarItem-75js': false,
        'dgmomljcrkmxsymAddButton': false,
        'tabToolbarItem-subs': false,
    };
    dgmomljcrkmxsymTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'tabToolbarItem-tnm4',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_tabToolbarItem-tnm4", this.lang, "新增"),
                    click: () => { this.viewModel.dgmomljcrkmxsymComponentViewmodel.dgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-e7fy',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_tabToolbarItem-e7fy", this.lang, "删除"),
                    click: () => { this.viewModel.dgmomljcrkmxsymComponentViewmodel.dgmomljcrkmxsymcomponentviewmodelbatchDelete1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-75js',
                    disable: false,
                    visible: false,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_tabToolbarItem-75js", this.lang, "批量编辑"),
                    click: () => { this.viewModel.dgmomljcrkmxsymComponentViewmodel.dgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'dgmomljcrkmxsymAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: false,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_dgmomljcrkmxsymAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.dgmomljcrkmxsymComponentViewmodel.dgmomljcrkmxsymAddItem1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-subs',
                    disable: false,
                    visible: false,
                    title: this.langService.transform("modalcontainer_3328_ljckwh_tabToolbarItem-subs", this.lang, "按钮"),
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
    dgmomljcrkmxsymtabpage = this.langService.transform("modalcontainer_3328_ljckwh_dgmomljcrkmxsym-tab-page", this.lang, "零件出库明细");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_3328_ljckwh_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_3328_ljckwh_Section/detail-section/subTitle", this.lang, "");
}