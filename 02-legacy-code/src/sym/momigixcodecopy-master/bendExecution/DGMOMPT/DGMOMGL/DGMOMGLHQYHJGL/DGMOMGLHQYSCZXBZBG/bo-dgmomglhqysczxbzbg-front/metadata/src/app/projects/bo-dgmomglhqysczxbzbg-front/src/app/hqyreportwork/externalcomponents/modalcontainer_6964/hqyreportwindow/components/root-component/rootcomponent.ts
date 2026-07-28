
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
import { Modalcontainer6964hqyreportwindowEventDeclaration } from '../../events/event';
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
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6964hqyreportwindowRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository } from '../../models/dgmomglsczxbzbgrepository';
import { Modalcontainer6964hqyreportwindowLangService } from '../../lang/lang-pipe';

import { Modalcontainer6964hqyreportwindowRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer6964hqyreportwindowRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer6964hqyreportwindowRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer6964hqyreportwindowLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer6964hqyreportwindowLoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer6964hqyreportwindowLoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer6964hqyreportwindowLoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer6964hqyreportwindowAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer6964hqyreportwindowEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer6964hqyreportwindowSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer6964hqyreportwindowCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer6964hqyreportwindowChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer6964hqyreportwindowChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer6964hqyreportwindowrootviewmodelLoadAndAdd1Handler } from '../../viewmodels/handlers/rootviewmodelloadandadd1handler';
import { Modalcontainer6964hqyreportwindowrootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { Modalcontainer6964hqyreportwindowrootviewmodelinitData_11Handler } from '../../viewmodels/handlers/rootviewmodelinitdata_11handler';
import { Modalcontainer6964hqyreportwindowtoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer6964hqyreportwindowrootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { Modalcontainer6964hqyreportwindowrootviewmodeltoolBarItemClick2Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick2handler';
import { Modalcontainer6964hqyreportwindowbasicformviewmodelinitData_12Handler } from '../../viewmodels/handlers/basicformviewmodelinitdata_12handler';
import { Modalcontainer6964hqyreportwindowtabToolbarItemClickHandler } from '../../viewmodels/handlers/tabtoolbaritemclickhandler';
import { Modalcontainer6964hqyreportwindowrootviewmodelSave1Handler } from '../../viewmodels/handlers/rootviewmodelsave1handler';
import { Modalcontainer6964hqyreportwindowtoolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { Modalcontainer6964hqyreportwindowrootviewmodelrefresh1Handler } from '../../viewmodels/handlers/rootviewmodelrefresh1handler';
import { Modalcontainer6964hqyreportwindowrootviewmodeluserAdd1Handler } from '../../viewmodels/handlers/rootviewmodeluseradd1handler';
import { Modalcontainer6964hqyreportwindowrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';
import { Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGProxy } from '../../models/dgmomglsczxbzbgproxy';
import { Modalcontainer1383selectreportuserRootComponent } from '../../externalcomponents/modalcontainer_1383/selectreportuser/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_1383' : Modalcontainer1383selectreportuserRootComponent
}

declare var System: any;
@Component({
    selector: 'app-hqyreportwindowcjw8componenthqyreportwindowrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HqyReportWindow-cjw8-component_hqyreportwindow_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository },
        Modalcontainer6964hqyreportwindowLangService,
        { provide: NAMESPACE, useValue: 'HqyReportWindow-cjw8-component_hqyreportwindow' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6964hqyreportwindowRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer6964hqyreportwindowRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer6964hqyreportwindowRootViewmodelUIState },
        HqyReportWindowFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'dfa79f77-0c78-4dad-9ff9-ebb17d51b299' },
        Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGProxy,
        Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository,
        { provide: ViewModel, useClass: Modalcontainer6964hqyreportwindowRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer6964hqyreportwindowEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer6964hqyreportwindowLangService },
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
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowLoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowLoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodelLoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodelinitData_11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowtoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodeltoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowbasicformviewmodelinitData_12Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowtabToolbarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodelSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowtoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodelrefresh1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodeluserAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowrootviewmodelClose1Handler, multi: true },
        ]
})
export class Modalcontainer6964hqyreportwindowRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer6964hqyreportwindowRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6964hqyreportwindowLangService,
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
        "id": "toolBarItem-n4v2",
        "text": this.langService.transform("modalcontainer_6964_hqyreportwindow_toolBarItem-n4v2", this.lang, "选择报工人"),
        "resourceId": "modalcontainer_6964_hqyreportwindow_toolBarItem-n4v2",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-8ukh",
        "text": this.langService.transform("modalcontainer_6964_hqyreportwindow_toolBarItem-8ukh", this.lang, "报工"),
        "resourceId": "modalcontainer_6964_hqyreportwindow_toolBarItem-8ukh",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-qqb1",
        "text": this.langService.transform("modalcontainer_6964_hqyreportwindow_toolBarItem-qqb1", this.lang, "取消"),
        "resourceId": "modalcontainer_6964_hqyreportwindow_toolBarItem-qqb1",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'toolBarItem-n4v2': false,
        'toolBarItem-8ukh': false,
        'toolBarItem-qqb1': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'toolBarItem-n4v2': true,
        'toolBarItem-8ukh': true,
        'toolBarItem-qqb1': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'toolBarItem-n4v2': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'toolBarItem-8ukh': 
                this.viewModel.toolBarItemClick2(args);
                this.trigger('windowsClick');
                break;
            case 'toolBarItem-qqb1': 
                this.viewModel.rootviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = {
        'dgmomhqybzbgdmxAddButton': !this.viewModel.stateMachine['canAddDetail'],
        'dgmomhqybzbgdmxRemoveButton': !this.viewModel.stateMachine['canRemoveDetail'],
    };
    tabsToolbarVisibleStates = {
        'dgmomhqybzbgdmxAddButton': false,
        'dgmomhqybzbgdmxRemoveButton': true,
    };
    dgmomhqybzbgdmxTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'dgmomhqybzbgdmxAddButton',
                    disable: !this.viewModel.stateMachine['canAddDetail'],
                    visible: false,
                    title: this.langService.transform("modalcontainer_6964_hqyreportwindow_dgmomhqybzbgdmxAddButton", this.lang, "新增"),
                    click: () => { this.viewModel.dgmomhqybzbgdmxComponentViewmodel.dgmomhqybzbgdmxAddItem1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'dgmomhqybzbgdmxRemoveButton',
                    disable: !this.viewModel.stateMachine['canRemoveDetail'],
                    visible: true,
                    title: this.langService.transform("modalcontainer_6964_hqyreportwindow_dgmomhqybzbgdmxRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.dgmomhqybzbgdmxComponentViewmodel.dgmomhqybzbgdmxRemoveItem1(); },
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    dgmomhqybzbgdmxtabpage = this.langService.transform("modalcontainer_6964_hqyreportwindow_dgmomhqybzbgdmx-tab-page", this.lang, "报工记录明细表");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_6964_hqyreportwindow_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_6964_hqyreportwindow_Section/detail-section/subTitle", this.lang, "");

    @NgSubscription({
        name: 'selectUser',
        token: 'HqyReportWindow-selectReportUser-6517714965',
        paramMapCollection: [
            {
                frameId: 'HqyReportWindow-cjw8-component_hqyreportwindow_root-component',
                from: 'selectdatas',
                to: 'userdatahqy'
            }
        ]
    })
    public selectUser(currentComponent: Modalcontainer6964hqyreportwindowRootComponent, eventArgs: any) {
        currentComponent.viewModel.rootviewmodeluserAdd1.call(this, eventArgs);
    }
}