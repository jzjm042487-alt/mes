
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
import { DGMOMGLHQYBZGLRepository } from '../../models/dgmomglhqybzglrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { rootviewmodelLoadNavList1Handler } from '../../viewmodels/handlers/rootviewmodelloadnavlist1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { rootviewmodeladdActEmployee1Handler } from '../../viewmodels/handlers/rootviewmodeladdactemployee1handler';
import { rootviewmodelopenDialogHandler } from '../../viewmodels/handlers/rootviewmodelopendialoghandler';
import { rootviewmodelopenDialog4Handler } from '../../viewmodels/handlers/rootviewmodelopendialog4handler';
import { rootviewmodelisDelete1Handler } from '../../viewmodels/handlers/rootviewmodelisdelete1handler';
import { rootviewmodelRemove1Handler } from '../../viewmodels/handlers/rootviewmodelremove1handler';
import { rootviewmodelrefresh1Handler } from '../../viewmodels/handlers/rootviewmodelrefresh1handler';
import { rootviewmodelisDelete2Handler } from '../../viewmodels/handlers/rootviewmodelisdelete2handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { rootviewmodelisDeletenew1Handler } from '../../viewmodels/handlers/rootviewmodelisdeletenew1handler';
import { rootviewmodelisDeletenew2Handler } from '../../viewmodels/handlers/rootviewmodelisdeletenew2handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelRemove2Handler } from '../../viewmodels/handlers/rootviewmodelremove2handler';
import { rootviewmodelRemove3Handler } from '../../viewmodels/handlers/rootviewmodelremove3handler';
import { rootviewmodelRemoveRows2Handler } from '../../viewmodels/handlers/rootviewmodelremoverows2handler';
import { rootviewmodelRemoveRows3Handler } from '../../viewmodels/handlers/rootviewmodelremoverows3handler';
import { rootviewmodelisDeletenew21Handler } from '../../viewmodels/handlers/rootviewmodelisdeletenew21handler';
import { rootviewmodelLoad2Handler } from '../../viewmodels/handlers/rootviewmodelload2handler';
import { DGMOMGLHQYSYMBZGLFormFrmControllerService as DGMOMGLHQYSYMBZGLFormFrmControllerService1 } from '../../services/dgmomglhqysymbzglform_frm_controller';
import { DGMOMGLSYMBZGLGLYHFormFrmControllerService as DGMOMGLSYMBZGLGLYHFormFrmControllerService1 } from '../../services/dgmomglsymbzglglyhform_frm_controller';
import { DGMOMGLHQYBZGLProxy } from '../../models/dgmomglhqybzglproxy';
import { Modalcontainer1443dgmomglsymbzglwhformRootComponent } from '../../externalcomponents/modalcontainer_1443/dgmomglsymbzglwhform/components/root-component/rootcomponent';
import { Modalcontainer5343dgmomglsymbzglglyhformRootComponent } from '../../externalcomponents/modalcontainer_5343/dgmomglsymbzglglyhform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_1443' : Modalcontainer1443dgmomglsymbzglwhformRootComponent,
    'modalcontainer_5343' : Modalcontainer5343dgmomglsymbzglglyhformRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYBZGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQYSYMBZGLFormFrmControllerService1,
        DGMOMGLSYMBZGLGLYHFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '4c28313f-4b46-4310-801f-94887066e621' },
        DGMOMGLHQYBZGLProxy,
        DGMOMGLHQYBZGLRepository,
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
        { provide: FORM_ID, useValue: "c6b1286a-818b-41f4-a796-18a97609b5b0" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoadNavList1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeladdActEmployee1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialogHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog4Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelisDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelrefresh1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelisDelete2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelisDeletenew1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelisDeletenew2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemove2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemove3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelisDeletenew21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad2Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: RootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];

    private _showType = 'modal';
    @Input()
    set showType(value) {
        this._showType = value;
    }
    get showType() {
        return this._showType;
    }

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
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("button-add", this.lang, "新增"),
        "resourceId": "button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("button-edit", this.lang, "编辑"),
        "resourceId": "button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "删除"),
        "resourceId": "button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-utx6",
        "text": this.langService.transform("toolBarItem-utx6", this.lang, "关联用户"),
        "resourceId": "toolBarItem-utx6",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-4mrv",
        "text": this.langService.transform("toolBarItem-4mrv", this.lang, "删除关联用户"),
        "resourceId": "toolBarItem-4mrv",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-8w87",
        "text": this.langService.transform("toolBarItem-8w87", this.lang, "按钮"),
        "resourceId": "toolBarItem-8w87",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': false,
        'button-edit': false,
        'button-delete': false,
        'toolBarItem-utx6': false,
        'toolBarItem-4mrv': false,
        'toolBarItem-8w87': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': true,
        'toolBarItem-utx6': true,
        'toolBarItem-4mrv': true,
        'toolBarItem-8w87': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
            case 'toolBarItem-utx6': 
                this.viewModel.rootviewmodelmymethod2(args);
                break;
            case 'toolBarItem-4mrv': 
                this.viewModel.rightDataGridComponentViewmodel.rootviewmodelbatchDelete1(args);
                break;
            case 'toolBarItem-8w87': 
                this.viewModel.rootviewmodelisDeletenew21(args);
                break;
        }
    }
    noahToolbarItems = [{
        "id": "toolBarItem-8ph6",
        "text": this.langService.transform("toolBarItem-8ph6", this.lang, "删除子表数据"),
        "resourceId": "toolBarItem-8ph6",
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

            case 'toolBarItem-8ph6': 
                this.viewModel.rootviewmodelRemoveRows2(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };

    @NgSubscription({
        name: 'SaveClick',
        token: 'DGMOMGLHQYSYMBZGLForm-DGMOMGLSYMBZGLWHForm-9764454251',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.rootviewmodelLoadNavList1.call(this, eventArgs);
    }
    header_6115_Options = {
        mainTitle: this.langService.transform("Header/header_6115/mainTitle", this.lang, "关联用户"),
        subTitle: this.langService.transform("Header/header_6115/subTitle", this.lang, ""),
        showIcon: true,
        iconName: "f-icon-page-title-record",
        iconCls: "f-text-orna-bill",
        pgShow: false,
        pgPreDisabled: false,
        pgNextDisabled: true,
        showViewChange: false,
        viewType: 'dropdown',
        toolbarCls: 'col-6',
        toolbarBtnSize: 'lg',
        toolbarPopDirection: 'default'
    };
    toolbarAllConfig = {"page":{"header_6115":["toolBarItem-8ph6"]}};
}