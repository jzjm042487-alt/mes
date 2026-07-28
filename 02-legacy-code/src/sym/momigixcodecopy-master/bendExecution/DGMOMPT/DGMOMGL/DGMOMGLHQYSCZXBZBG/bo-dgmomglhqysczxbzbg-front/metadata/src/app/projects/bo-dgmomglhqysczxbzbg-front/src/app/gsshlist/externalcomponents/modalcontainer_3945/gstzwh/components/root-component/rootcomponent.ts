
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
import { Modalcontainer3945gstzwhEventDeclaration } from '../../events/event';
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

import { Modalcontainer3945gstzwhRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer3945gstzwhDispatchOrderRepository } from '../../models/dispatchorderrepository';
import { Modalcontainer3945gstzwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer3945gstzwhRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer3945gstzwhRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer3945gstzwhRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer3945gstzwhLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer3945gstzwhAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer3945gstzwhEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer3945gstzwhSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer3945gstzwhCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer3945gstzwhRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer3945gstzwhrootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { Modalcontainer3945gstzwhrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer3945gstzwhrootviewmodelsave1Handler } from '../../viewmodels/handlers/rootviewmodelsave1handler';
import { GSTZWHFrmControllerService as GSTZWHFrmControllerService1 } from '../../services/gstzwh_frm_controller';
import { Modalcontainer3945gstzwhDispatchOrderProxy } from '../../models/dispatchorderproxy';

@Component({
    selector: 'app-gstzwhnf9kcomponentgstzwhrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GSTZWH-nf9k-component_gstzwh_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3945gstzwhDispatchOrderRepository },
        Modalcontainer3945gstzwhLangService,
        { provide: NAMESPACE, useValue: 'GSTZWH-nf9k-component_gstzwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3945gstzwhRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer3945gstzwhRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer3945gstzwhRootViewmodelUIState },
        GSTZWHFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'bad445a0-e98f-442e-aa2f-ac24c666ff00' },
        Modalcontainer3945gstzwhDispatchOrderProxy,
        Modalcontainer3945gstzwhDispatchOrderRepository,
        { provide: ViewModel, useClass: Modalcontainer3945gstzwhRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer3945gstzwhEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer3945gstzwhLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhrootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3945gstzwhrootviewmodelsave1Handler, multi: true },
        ]
})
export class Modalcontainer3945gstzwhRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer3945gstzwhRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3945gstzwhLangService,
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
        "text": this.langService.transform("modalcontainer_3945_gstzwh_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_3945_gstzwh_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_3945_gstzwh_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_3945_gstzwh_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_3945_gstzwh_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_3945_gstzwh_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_3945_gstzwh_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_3945_gstzwh_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_3945_gstzwh_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_3945_gstzwh_button-delete",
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
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'button-delete': false,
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
                this.viewModel.rootviewmodelsave1(args);
                this.trigger('saveClick');
                break;
            case 'button-cancel': 
                this.viewModel.rootviewmodelClose1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    querySchemeContainerYkat = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemecontainerykatMainTitle = this.langService.transform("modalcontainer_3945_gstzwh_Section/query-scheme-container-ykat/mainTitle", this.lang, "");
    SectionqueryschemecontainerykatSubTitle = this.langService.transform("modalcontainer_3945_gstzwh_Section/query-scheme-container-ykat/subTitle", this.lang, "");
    filterTextqueryschemeykat = this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/filterText", this.lang, "");
    QuerySolutionqueryschemeykat = this.langService.transform("modalcontainer_3945_gstzwh_query-scheme-ykat", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemeykat = [
        {
            "id": "875a0fda-074b-4ade-afcf-3882825a386f",
            "labelCode": "jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f", this.lang, "工号"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder", this.lang, ""),
            "control": {"id":"875a0fda-074b-4ade-afcf-3882825a386f","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
            "labelCode": "partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder", this.lang, ""),
            "control": {"id":"d8b46e3b-0f31-4e6e-8205-a84bf534fda1","controltype":"text","require":false}
        },
        {
            "id": "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
            "labelCode": "processNo",
            "code": "processNo",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder", this.lang, ""),
            "control": {"id":"0d619d23-fe77-4f55-bc80-2f7aa6f050af","controltype":"text","require":false}
        },
        {
            "id": "3b683989-3012-4b8f-bfd7-c2a58ebea042",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042", this.lang, "流程号"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder", this.lang, ""),
            "control": {"id":"3b683989-3012-4b8f-bfd7-c2a58ebea042","controltype":"text","require":false}
        },
        {
            "id": "0c73fd36-f01a-428f-b9bf-147eb661bf63",
            "labelCode": "processName",
            "code": "processName",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63/placeHolder", this.lang, ""),
            "control": {"id":"0c73fd36-f01a-428f-b9bf-147eb661bf63","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
    presetFieldConfigsqueryschemeykat = [
        {
            "id": "875a0fda-074b-4ade-afcf-3882825a386f",
            "labelCode": "jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f", this.lang, "工号"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder", this.lang, ""),
            "control": {"id":"875a0fda-074b-4ade-afcf-3882825a386f","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
            "labelCode": "partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder", this.lang, ""),
            "control": {"id":"d8b46e3b-0f31-4e6e-8205-a84bf534fda1","controltype":"text","require":false}
        },
        {
            "id": "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
            "labelCode": "processNo",
            "code": "processNo",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder", this.lang, ""),
            "control": {"id":"0d619d23-fe77-4f55-bc80-2f7aa6f050af","controltype":"text","require":false}
        },
        {
            "id": "0c73fd36-f01a-428f-b9bf-147eb661bf63",
            "labelCode": "processName",
            "code": "processName",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63/placeHolder", this.lang, ""),
            "control": {"id":"0c73fd36-f01a-428f-b9bf-147eb661bf63","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "3b683989-3012-4b8f-bfd7-c2a58ebea042",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042", this.lang, "流程号"),
            "placeHolder": this.langService.transform("modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder", this.lang, ""),
            "control": {"id":"3b683989-3012-4b8f-bfd7-c2a58ebea042","controltype":"text","require":false}
        }]
                
                
}