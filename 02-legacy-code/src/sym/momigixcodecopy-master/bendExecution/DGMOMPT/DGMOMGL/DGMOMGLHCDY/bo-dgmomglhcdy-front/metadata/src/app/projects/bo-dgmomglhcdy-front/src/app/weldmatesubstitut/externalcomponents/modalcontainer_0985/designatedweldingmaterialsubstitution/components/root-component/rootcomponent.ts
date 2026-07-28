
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
import { Modalcontainer0985designatedweldingmaterialsubstitutionEventDeclaration } from '../../events/event';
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
import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository } from '../../models/dgmomglhcdyrepository';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLangService } from '../../lang/lang-pipe';

import { Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodeladdmaterial1Handler } from '../../viewmodels/handlers/rootviewmodeladdmaterial1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodeladdcomponent1Handler } from '../../viewmodels/handlers/rootviewmodeladdcomponent1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutiontoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelSaveAndClose1Handler } from '../../viewmodels/handlers/rootviewmodelsaveandclose1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelmysave1Handler } from '../../viewmodels/handlers/rootviewmodelmysave1handler';
import { DesignatedWeldingMaterialSubstitutionFrmControllerService as DesignatedWeldingMaterialSubstitutionFrmControllerService1 } from '../../services/designatedweldingmaterialsubstitution_frm_controller';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYProxy } from '../../models/dgmomglhcdyproxy';

@Component({
    selector: 'app-designatedweldingmaterialsubstitution8k7qcomponentdesignatedweldingmaterialsubstitutionrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository },
        Modalcontainer0985designatedweldingmaterialsubstitutionLangService,
        { provide: NAMESPACE, useValue: 'DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelUIState },
        DesignatedWeldingMaterialSubstitutionFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'a1085492-7ec8-46ee-9ed2-263b5676299e' },
        Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYProxy,
        Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository,
        { provide: ViewModel, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer0985designatedweldingmaterialsubstitutionLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodeladdmaterial1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodeladdcomponent1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutiontoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelSaveAndClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelmysave1Handler, multi: true },
        ]
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('helpId')
    helpId: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0985designatedweldingmaterialsubstitutionLangService,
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
        this.viewModel.Load1(); 
    } 
    helpIdLookupPicking = (data) => {
        return this.viewModel.dgmomglhcdymxComponentViewmodel.dgmomglhcdymxcomponentviewmodelcheckCurrentRow1.call(this, data);
    }; 
    helpIdLookupPicked = (data) => {
        return this.viewModel.dgmomglhcdymxComponentViewmodel.dgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1.call(this, data);
    }; 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_button-edit",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_button-save",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_0985_designatedweldingmaterialsubstitution_button-cancel",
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
        'button-add': false,
        'button-edit': false,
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
                this.viewModel.rootviewmodelmysave1(args);
                this.trigger('SaveClick');
                break;
            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = {
        'dgmomglhcdymxAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'dgmomglhcdymxRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
    };
    tabsToolbarVisibleStates = {
        'dgmomglhcdymxAddButton': true,
        'dgmomglhcdymxRemoveButton': true,
    };
    dgmomglhcdymxTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'dgmomglhcdymxAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_dgmomglhcdymxAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.dgmomglhcdymxComponentViewmodel.dgmomglhcdymxcomponentviewmodelopenHiddenHelp1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'dgmomglhcdymxRemoveButton',
                    disable: !this.viewModel.stateMachine['canRemoveDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_dgmomglhcdymxRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.dgmomglhcdymxComponentViewmodel.rootviewmodelbatchDelete1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    dgmomglhcdymxtabpage = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_dgmomglhcdymx-tab-page", this.lang, "焊材代用信息");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_Section/detail-section/subTitle", this.lang, "");
    LookupEdithelpIdDialogTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_LookupEdit/helpId/dialogTitle", this.lang, "");
    helpId_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_LookupEdit/helpId/placeHolder", this.lang, "");
    helpIdQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
}