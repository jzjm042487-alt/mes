
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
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
import { DGMOMGLHQYCZGLRepository } from '../../models/dgmomglhqyczglrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Search1Handler } from '../../viewmodels/handlers/search1handler';
import { RemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { View1Handler } from '../../viewmodels/handlers/view1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Filter1Handler } from '../../viewmodels/handlers/filter1handler';
import { dataImport1Handler } from '../../viewmodels/handlers/dataimport1handler';
import { dataExport1Handler } from '../../viewmodels/handlers/dataexport1handler';
import { listDataExport1Handler } from '../../viewmodels/handlers/listdataexport1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { DGMOMGLHQYCZGLFormFrmControllerService as DGMOMGLHQYCZGLFormFrmControllerService1 } from '../../services/dgmomglhqyczglform_frm_controller';
import { DIP_DATAIE_SERVICE } from '@gsp-dip/data-imp-exp';
import { DGMOMGLHQYCZGLProxy } from '../../models/dgmomglhqyczglproxy';
import { Modalcontainer8888dgmomglhqyczglwhformRootComponent } from '../../externalcomponents/modalcontainer_8888/dgmomglhqyczglwhform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_8888' : Modalcontainer8888dgmomglhqyczglwhformRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYCZGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQYCZGLFormFrmControllerService1,
        DIP_DATAIE_SERVICE,
        FrameworkSessionService,
        UriService,
        DGMOMGLHQYCZGLProxy,
        DGMOMGLHQYCZGLRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "70dc4ed4-6ed8-4fb3-b15d-24fb7254069e" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Search1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: View1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Filter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dataImport1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dataExport1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: listDataExport1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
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
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'toolBarItem-sg1c': !this.viewModel.stateMachine['canEdit'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
                'button-data-import': false,
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'toolBarItem-sg1c': true,
            'button-delete': true,
            'button-data-import': true,
        }
            this.pageHeaderToolbarToolbarItemsVisibleStates.next(pageHeaderToolbarToolbarItemsvisibleStates);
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
        this.viewModel.Filter1(); 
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
        "id": "toolBarItem-sg1c",
        "text": this.langService.transform("toolBarItem-sg1c", this.lang, "编辑"),
        "resourceId": "toolBarItem-sg1c",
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
        "id": "button-data-import",
        "text": this.langService.transform("button-data-import", this.lang, "导入"),
        "resourceId": "button-data-import",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'toolBarItem-sg1c': 
                this.viewModel.rootviewmodelopenDialog2(args);
                break;
            case 'button-delete': 
                this.viewModel.RemoveRows1(args);
                break;
            case 'button-data-import': 
                this.viewModel.dataImport1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeContainerYf35 = {
        position: 'inHead',
        contents: [
        ]
    }
    Sectionqueryschemecontaineryf35MainTitle = this.langService.transform("Section/query-scheme-container-yf35/mainTitle", this.lang, "");
    Sectionqueryschemecontaineryf35SubTitle = this.langService.transform("Section/query-scheme-container-yf35/subTitle", this.lang, "");
    filterTextqueryschemeyf35 = this.langService.transform("QueryScheme/query-scheme-yf35/filterText", this.lang, "筛选");
    QuerySolutionqueryschemeyf35 = this.langService.transform("query-scheme-yf35", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemeyf35 = [
        {
            "id": "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
            "labelCode": "MomMaterialPage",
            "code": "MomMaterialPage",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/620ab94d-1030-493f-bf2b-e7e008c6ea3a", this.lang, "材料分类"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/620ab94d-1030-493f-bf2b-e7e008c6ea3a/placeHolder", this.lang, ""),
            "control": {"id":"620ab94d-1030-493f-bf2b-e7e008c6ea3a","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
            "labelCode": "MomWorkshop.MomWorkshop_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/b72c7f14-ec15-46a7-8d95-e89f49f72af0", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/b72c7f14-ec15-46a7-8d95-e89f49f72af0/placeHolder", this.lang, ""),
            "control": {"id":"b72c7f14-ec15-46a7-8d95-e89f49f72af0","controltype":"text","require":false}
        },
        {
            "id": "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
            "labelCode": "MomMaterialType",
            "code": "MomMaterialType",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19", this.lang, "材料类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/0", this.lang, "合金钢")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/1", this.lang, "非合金钢")
                    }]
            }
        },
        {
            "id": "b40f269b-4638-40f4-8d2d-481367df93ad",
            "labelCode": "MomMaterialQuality",
            "code": "MomMaterialQuality",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/b40f269b-4638-40f4-8d2d-481367df93ad", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/b40f269b-4638-40f4-8d2d-481367df93ad/placeHolder", this.lang, ""),
            "control": {"id":"b40f269b-4638-40f4-8d2d-481367df93ad","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryschemeyf35 = [
        {
            "id": "620ab94d-1030-493f-bf2b-e7e008c6ea3a",
            "labelCode": "MomMaterialPage",
            "code": "MomMaterialPage",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/620ab94d-1030-493f-bf2b-e7e008c6ea3a", this.lang, "材料分类"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/620ab94d-1030-493f-bf2b-e7e008c6ea3a/placeHolder", this.lang, ""),
            "control": {"id":"620ab94d-1030-493f-bf2b-e7e008c6ea3a","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "b72c7f14-ec15-46a7-8d95-e89f49f72af0",
            "labelCode": "MomWorkshop.MomWorkshop_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/b72c7f14-ec15-46a7-8d95-e89f49f72af0", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/b72c7f14-ec15-46a7-8d95-e89f49f72af0/placeHolder", this.lang, ""),
            "control": {"id":"b72c7f14-ec15-46a7-8d95-e89f49f72af0","controltype":"text","require":false}
        },
        {
            "id": "4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19",
            "labelCode": "MomMaterialType",
            "code": "MomMaterialType",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19", this.lang, "材料类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/0", this.lang, "合金钢")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-yf35/4d70a2ae-ec2d-4e6f-89b5-234ceea5aa19/control/enumValues/1", this.lang, "非合金钢")
                    }]
            }
        },
        {
            "id": "b40f269b-4638-40f4-8d2d-481367df93ad",
            "labelCode": "MomMaterialQuality",
            "code": "MomMaterialQuality",
            "name": this.langService.transform("QueryScheme/query-scheme-yf35/b40f269b-4638-40f4-8d2d-481367df93ad", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-yf35/b40f269b-4638-40f4-8d2d-481367df93ad/placeHolder", this.lang, ""),
            "control": {"id":"b40f269b-4638-40f4-8d2d-481367df93ad","controltype":"text","require":false}
        }]
                
                

    @NgSubscription({
        name: 'ClickSave',
        token: 'DGMOMGLHQYCZGLForm-DGMOMGLHQYCZGLWHForm-4577614294',
    })
    public ClickSave(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}